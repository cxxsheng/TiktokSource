package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05e2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1442705e2 {
    public final XrRoomInfo LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final C1IOM LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ() {
        FragmentActivity fragmentActivity;
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView;
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "SafeGuard/SafeGuardDialogHelper", "context is null", 1);
            return false;
        }
        if (this.LJI.LJ.invoke().booleanValue()) {
            return true;
        }
        final C05BM c05bm = new C05BM();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivity, 0);
        duxInfoPanelView.setTitle(this.LIZJ);
        duxInfoPanelView.setDesc(this.LIZLLL);
        if (StringsKt__StringsKt.isBlank(this.LJFF)) {
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(fragmentActivity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnText(this.LJ);
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS16S0200000_2(this, c05bm, 182));
            duxInfoPanelDoubleBtnActionView = duxInfoPanelSingleBtnActionView;
        } else {
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView2 = new DuxInfoPanelDoubleBtnActionView(fragmentActivity, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            duxInfoPanelDoubleBtnActionView2.configLeftBtn(this.LJFF, new ACListenerS16S0200000_2(this, c05bm, 183));
            duxInfoPanelDoubleBtnActionView2.configRightBtn(this.LJ, new ACListenerS16S0200000_2(this, c05bm, 184));
            duxInfoPanelDoubleBtnActionView = duxInfoPanelDoubleBtnActionView2;
        }
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        ImageView topImgView = duxInfoPanelView.getTopImgView();
        ViewGroup.LayoutParams layoutParams = topImgView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            AhaUtil.Companion.getClass();
            marginLayoutParams.width = C1865690yXc.LIZ(90.0f);
            marginLayoutParams.height = C1865690yXc.LIZ(90.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topImgView, marginLayoutParams);
            duxInfoPanelView.getTopImgView().setImageResource(this.LIZIZ);
            builder.content(duxInfoPanelView);
            builder.allowHeaderFloating(true);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS16S0200000_2(booleanRef, c05bm, 185));
            builder.header(basicPanelDefaultHeader);
            builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.05BO
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.LJI.LIZLLL.invoke(Boolean.valueOf(booleanRef.element));
                }
            });
            DuxBasicPanel duxBasicPanelBuild = builder.build();
            c05bm.LIZ = duxBasicPanelBuild;
            duxBasicPanelBuild.show(fragmentActivity.getSupportFragmentManager(), "SafeGuardDialog");
            this.LJI.LIZ.invoke();
            XrRoomInfo xrRoomInfo = this.LIZ;
            if (xrRoomInfo != null) {
                xrRoomInfo.LJJJI(new InterfaceC1813980xCD() { // from class: X.05e3
                    @Override // X.InterfaceC1813980xCD
                    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                        DuxBasicPanel duxBasicPanel;
                        Dialog dialog;
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        if (toState == RoomState.END && (duxBasicPanel = c05bm.LIZ) != null && (dialog = duxBasicPanel.getDialog()) != null && dialog.isShowing()) {
                            final C05BM c05bm2 = c05bm;
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.05BN
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DuxBasicPanel duxBasicPanel2 = c05bm2.LIZ;
                                    if (duxBasicPanel2 != null) {
                                        duxBasicPanel2.dismiss();
                                    }
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC1813980xCD
                    public final void LJFF(XrRoomInfo xrRoomInfo2, RoomState roomState, RoomState roomState2, Object obj) {
                        C1442905e4.LIZ(xrRoomInfo2, roomState, roomState2);
                    }
                });
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public C1442705e2(XrRoomInfo xrRoomInfo, int i, String title, String content, String confirm, String refuse, C1IOM actions) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(refuse, "refuse");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.LIZ = xrRoomInfo;
        this.LIZIZ = i;
        this.LIZJ = title;
        this.LIZLLL = content;
        this.LJ = confirm;
        this.LJFF = refuse;
        this.LJI = actions;
    }
}

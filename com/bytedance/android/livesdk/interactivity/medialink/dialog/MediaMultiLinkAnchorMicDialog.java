package com.bytedance.android.livesdk.interactivity.medialink.dialog;

import X.C1233304lM;
import X.C1478810oTc;
import X.C1485210odw;
import X.C1621630sBy;
import X.C17IL;
import X.C17IM;
import X.C17IN;
import X.C17IO;
import X.C17IV;
import X.C17JI;
import X.C21044317Gs;
import X.C21044717Gw;
import X.C21047817Ib;
import X.C306510Bt8;
import X.InterfaceC1448760nh9;
import X.InterfaceC21044417Gt;
import X.InterfaceC306520Bt9;
import Y.ACListenerS80S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.presenter.MediaMultiLinkAnchorMicPresenter;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS154S0110000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAnchorMicDialog extends CommonBottomDialog implements InterfaceC1448760nh9 {
    public static final C17IM Companion = new Object() { // from class: X.17IM
    };
    public final DataCenter dataCenter;
    public final String linkerID;
    public MediaMultiLinkAnchorMicPresenter mPresenter;
    public final String uid;
    public final int windowFollowState;

    private final String getButtonType(boolean z, boolean z2) {
        return !z ? "" : z2 ? "average" : "enlarge";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3f56;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final String getLinkerID() {
        return this.linkerID;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getWindowFollowState() {
        return this.windowFollowState;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MediaMultiLinkAnchorMicPresenter mediaMultiLinkAnchorMicPresenter = this.mPresenter;
        if (mediaMultiLinkAnchorMicPresenter != null) {
            mediaMultiLinkAnchorMicPresenter.detachView();
        }
    }

    private final void tryQueryUser() {
        MediaMultiLinkAnchorMicPresenter mediaMultiLinkAnchorMicPresenter;
        if (this.windowFollowState == 0 && (mediaMultiLinkAnchorMicPresenter = this.mPresenter) != null) {
            mediaMultiLinkAnchorMicPresenter.LJJJJLI(this.uid, new ALambdaS886S0100000_2(this, 135));
        }
    }

    public void onFollowOperationSuccess(C1485210odw c1485210odw) {
        dismiss();
    }

    public void onFollowOperationFailed(Throwable th) {
        if (th instanceof ApiServerException) {
            C1478810oTc.LIZIZ(getContext(), ((ApiServerException) th).getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String strRelease;
        boolean z;
        boolean z2;
        final boolean z3;
        String strLJJIII;
        int i;
        String strLJJIII2;
        int i2;
        ViewGroup viewGroup;
        int i3;
        int i4;
        C17JI linkUserCenter;
        AnchorLinkUser guestInfo;
        User user;
        super.onCreate(bundle);
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        final C17IV c17ivR5 = null;
        if (interfaceC306520Bt9LIZ == null || (linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter()) == null || (guestInfo = linkUserCenter.getGuestInfo(this.uid, null)) == null || (user = guestInfo.getUser()) == null || (strRelease = user.getNickName()) == null) {
            strRelease = "";
        }
        boolean z4 = false;
        if (strRelease.length() > 12) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strRelease.substring(0, 11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strRelease = StringBuilderCache.release(sb);
        }
        TextView textView = (TextView) findViewById(R.id._1ah_res_0x7f0ab1d5);
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f11a624, strRelease));
        }
        C17IO.Z3.getClass();
        C17IO c17ioLIZ = C17IL.LIZ();
        if (c17ioLIZ != null && c17ioLIZ.LLLLJI(this.uid)) {
            z = true;
        } else {
            z = false;
        }
        if (C21047817Ib.LJ() && C21047817Ib.LJI() == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (viewGroup = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4)) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1233304lM c1233304lM = new C1233304lM(context);
            if (z) {
                i3 = R.string.__res_0x7f11a618;
            } else {
                i3 = R.string.__res_0x7f11a61a;
            }
            String strLJJIII3 = C1621630sBy.LJJIII(i3);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            c1233304lM.setDesc(strLJJIII3);
            if (z) {
                i4 = R.drawable.__res_0x7f086f4d;
            } else {
                i4 = R.drawable.__res_0x7f086f4e;
            }
            c1233304lM.setIcon(i4);
            c1233304lM.setOnClick(new ALambdaS154S0110000_43(this, z, 0));
            viewGroup.addView(c1233304lM);
        }
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null && (c17ivR5 = interfaceC21044417GtLIZ.R5()) != null && c17ivR5.LJ(this.uid, this.linkerID)) {
            z3 = true;
        } else {
            z3 = false;
        }
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1233304lM c1233304lM2 = new C1233304lM(context2);
            if (z3) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a626);
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a622);
            }
            Intrinsics.checkNotNull(strLJJIII2);
            c1233304lM2.setDesc(strLJJIII2);
            if (z3) {
                i2 = R.drawable.__res_0x7f086f56;
            } else {
                i2 = R.drawable.__res_0x7f086f51;
            }
            c1233304lM2.setIcon(i2);
            c1233304lM2.setOnClick(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkAnchorMicDialog$onCreate$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C17IN c17in = c17ivR5;
                    if (c17in != null) {
                        c17in.LIZ(this.getUid(), this.getLinkerID(), !z3, C21044717Gw.LIZ, false);
                    }
                    this.dismiss();
                    return Unit.INSTANCE;
                }
            });
            viewGroup2.addView(c1233304lM2);
        }
        int i5 = this.windowFollowState;
        if (i5 != 0) {
            if (i5 == 2) {
                z4 = true;
            }
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
            if (viewGroup3 != null) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1233304lM c1233304lM3 = new C1233304lM(context3);
                if (z4) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a625);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a61f);
                }
                Intrinsics.checkNotNull(strLJJIII);
                c1233304lM3.setDesc(strLJJIII);
                if (z4) {
                    i = R.drawable.__res_0x7f086f54;
                } else {
                    i = R.drawable.__res_0x7f086f4f;
                }
                c1233304lM3.setIcon(i);
                c1233304lM3.setOnClick(new ALambdaS154S0110000_43(this, z4, 1));
                viewGroup3.addView(c1233304lM3);
            }
        }
        ViewGroup viewGroup4 = (ViewGroup) findViewById(R.id._1ag_res_0x7f0ab1d4);
        if (viewGroup4 != null) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            C1233304lM c1233304lM4 = new C1233304lM(context4);
            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a627);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            c1233304lM4.setDesc(strLJJIII4);
            c1233304lM4.setIcon(R.drawable.__res_0x7f086f58);
            c1233304lM4.setOnClick(new ALambdaS874S0100000_43(this, 88));
            viewGroup4.addView(c1233304lM4);
        }
        if (C21047817Ib.LJ()) {
            View viewFindViewById = findViewById(R.id._1ai_res_0x7f0ab1d6);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS80S0100000_43(this, 18));
            }
            View viewFindViewById2 = findViewById(R.id._1ai_res_0x7f0ab1d6);
            if (viewFindViewById2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(viewFindViewById2, true);
            }
        }
        MediaMultiLinkAnchorMicPresenter mediaMultiLinkAnchorMicPresenter = new MediaMultiLinkAnchorMicPresenter();
        this.mPresenter = mediaMultiLinkAnchorMicPresenter;
        mediaMultiLinkAnchorMicPresenter.LJJJJL(this);
        tryQueryUser();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMultiLinkAnchorMicDialog(Context context, String uid, String linkerID, DataCenter dataCenter, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.uid = uid;
        this.linkerID = linkerID;
        this.dataCenter = dataCenter;
        this.windowFollowState = i;
    }
}

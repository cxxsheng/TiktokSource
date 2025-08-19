package X;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.FullScreenResolutionPanelPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionChangeViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842800Wv5 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<IEPVideoResolution> a = new ArrayList();
    public IEPVideoResolution b;
    public final /* synthetic */ FullScreenResolutionPanelPresenter c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C842800Wv5(FullScreenResolutionPanelPresenter fullScreenResolutionPanelPresenter) {
        this.c = fullScreenResolutionPanelPresenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final DuxTextView duxTextView = new DuxTextView(QPresenterKt.getContext(this.c), null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-1, -2));
        duxTextView.setSingleLine();
        duxTextView.setTextSpec(DuxTextView.TextSpec.H4);
        duxTextView.setGravity(17);
        duxTextView.setTextColor(C842960WvL.LIZ(R.color.white));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        return new RecyclerView.ViewHolder(duxTextView) { // from class: X.0Wv6
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        final IEPVideoResolution resolution;
        int i2;
        TextView textView;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        float f = 20;
        final boolean z = true;
        holder.itemView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (i >= 0 && i <= CollectionsKt__CollectionsKt.getLastIndex(this.a)) {
            resolution = (IEPVideoResolution) ((ArrayList) this.a).get(i);
        } else {
            resolution = IEPVideoResolution.SuperHigh;
        }
        if (resolution != this.b) {
            z = false;
        }
        final View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        final FullScreenResolutionPanelPresenter fullScreenResolutionPanelPresenter = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0Wv4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC842790Wv4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC842790Wv4 viewOnClickListenerC842790Wv4, View view) {
                String simpleName;
                IBaseHostStorage iBaseHostStorage;
                if (!C0FT2.LIZ(itemView)) {
                    if (!z) {
                        C842800Wv5 c842800Wv5 = this;
                        IEPVideoResolution resolution2 = resolution;
                        c842800Wv5.getClass();
                        Intrinsics.checkNotNullParameter(resolution2, "resolution");
                        IEPVideoResolution iEPVideoResolutionFromStr = IEPVideoResolution.fromStr(String.valueOf(c842800Wv5.b));
                        Intrinsics.checkNotNullExpressionValue(iEPVideoResolutionFromStr, "fromStr(...)");
                        IEPVideoResolution iEPVideoResolutionFromStr2 = IEPVideoResolution.fromStr(resolution2.toString());
                        Intrinsics.checkNotNullExpressionValue(iEPVideoResolutionFromStr2, "fromStr(...)");
                        HashMap<String, String> commonParams = c842800Wv5.c.o0().Zk1();
                        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
                        C842870WvC c842870WvC = new C842870WvC();
                        c842870WvC.LIZ(ResolutionUtil.LIZJ(iEPVideoResolutionFromStr), "resolution_begin");
                        c842870WvC.LIZ(ResolutionUtil.LIZJ(iEPVideoResolutionFromStr2), "resolution_end");
                        c842870WvC.LJ(commonParams);
                        C843850Wwm.LIZ("ep_switch_resolution", c842870WvC.LIZ);
                        c842800Wv5.b = resolution2;
                        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(c842800Wv5.c);
                        if (interfaceC843780WwfLIZIZ != null) {
                            interfaceC843780WwfLIZIZ.LJIIIIZZ(resolution2);
                        }
                        ResolutionChangeViewModel resolutionChangeViewModel = (ResolutionChangeViewModel) c842800Wv5.c.q.getValue();
                        resolutionChangeViewModel.getClass();
                        resolutionChangeViewModel.el1(new ALambdaS545S0200000_20(resolutionChangeViewModel, resolution2, 20));
                        Long lValueOf = Long.valueOf(c842800Wv5.c.X());
                        IEPVideoResolution iEPVideoResolutionFromStr3 = IEPVideoResolution.fromStr(resolution2.toString());
                        Intrinsics.checkNotNullExpressionValue(iEPVideoResolutionFromStr3, "fromStr(...)");
                        String strLIZ = ResolutionUtil.LIZ(lValueOf);
                        if (strLIZ != null && (iBaseHostStorage = (IBaseHostStorage) ResolutionUtil.LIZ.getValue()) != null) {
                            String string = iEPVideoResolutionFromStr3.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            iBaseHostStorage.storeString("ep_classroom_video_lesson_resolution_repo", strLIZ, string);
                        }
                        c842800Wv5.notifyDataSetChanged();
                    }
                    fullScreenResolutionPanelPresenter.x0().kl1(false);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC842790Wv4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.res11.FullScreenResolutionPanelPresenter$ResolutionListAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_classroom_course_video_resolution_FullScreenResolutionPanelPresenter$ResolutionListAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (z) {
            i2 = R.color.__res_0x7f060156;
        } else {
            i2 = R.color.white;
        }
        View view = holder.itemView;
        if ((view instanceof DuxTextView) && (textView = (TextView) view) != null) {
            Lazy lazy = ResolutionUtil.LIZ;
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            switch (C20263714Am.LIZ[resolution.ordinal()]) {
                case 2:
                    str = "360P-流畅";
                    break;
                case 3:
                    str = "480P-标清";
                    break;
                case 4:
                    str = "720P-高清";
                    break;
                case 5:
                    str = "1080P-超清";
                    break;
                case 6:
                    str = "4k";
                    break;
                case 7:
                    str = "2k";
                    break;
                default:
                    str = "自动";
                    break;
            }
            textView.setText(str);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i2));
        }
    }
}

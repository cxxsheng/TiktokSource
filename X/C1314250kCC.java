package X;

import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.SelectVideoModule$initView$4;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.VideoSelectVM;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0kCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314250kCC extends AbstractC1314280kCF implements CoroutineScope {
    public final /* synthetic */ CoroutineScope b;
    public final PreviewVideoConfig c;
    public final String d;
    public final AbstractC1314320kCJ e;
    public final C1314260kCD f;
    public DmtTextView g;
    public DmtTextView h;
    public C1314310kCI i;
    public VideoSelectVM j;
    public boolean k;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZJ() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // X.AbstractC1314280kCF
    public final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uh7);
        if (textView != null) {
            textView.setText(this.e.LJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ViewOnClickListenerC1228504ka(1000L, new ACListenerS65S0100000_28(this, 21)));
        }
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uj2);
        if (dmtTextView != null) {
            dmtTextView.setText(this.e.LIZ());
        } else {
            dmtTextView = null;
        }
        this.g = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ukr);
        if (dmtTextView2 != null) {
            dmtTextView2.setText(this.e.LIZJ());
        } else {
            dmtTextView2 = null;
        }
        this.h = dmtTextView2;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new SelectVideoModule$initView$4(this, null), 3, null);
        this.i = (C1314310kCI) ViewModelProviders.of(this.f).get(C1314310kCI.class);
        VideoSelectVM videoSelectVM = (VideoSelectVM) ViewModelProviders.of(this.f).get(VideoSelectVM.class);
        videoSelectVM.b.observe(this.f, new C1170104bA(new ALambdaS912S0100000_28(this, 79)));
        this.j = videoSelectVM;
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZIZ(Context context, LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        PreviewVideoConfig previewVideoConfig = this.c;
        C1302080jsZ.LIZLLL(previewVideoConfig.b, previewVideoConfig.c, previewVideoConfig.e, previewVideoConfig.f, previewVideoConfig.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1314250kCC(PreviewVideoConfig videoConfig, String str, AbstractC1314320kCJ widgetsConfig, C1314260kCD fragment) {
        super(R.id.uh9);
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(widgetsConfig, "widgetsConfig");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = CoroutineScopeKt.MainScope();
        this.c = videoConfig;
        this.d = str;
        this.e = widgetsConfig;
        this.f = fragment;
    }
}

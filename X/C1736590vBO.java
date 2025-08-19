package X;

import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.alphaplayer.AlphaVideoView;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736590vBO extends ExViewStub {
    public static boolean h;
    public final LifecycleOwner a;
    public final String b;
    public AlphaVideoView c;
    public String d;
    public final Set<InterfaceC1736660vBV> e;
    public final C1736500vBF f;
    public final C1736640vBT g;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d18dd;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        LIZJ(true);
    }

    public final void LIZJ(boolean z) {
        C2354571GzU c2354571GzU;
        try {
            setVisibility(8);
            AlphaVideoView alphaVideoView = this.c;
            if (alphaVideoView != null && (c2354571GzU = alphaVideoView.b) != null) {
                c2354571GzU.LIZJ(alphaVideoView.a);
                alphaVideoView.b.release();
            }
            if (h) {
                h = false;
                Set<InterfaceC1736660vBV> set = this.e;
                if (set != null) {
                    Iterator<InterfaceC1736660vBV> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(z);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.alp.alp5", "stoplalpvi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0vBF] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vBT] */
    public C1736590vBO(LifecycleOwner owner, ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.a = owner;
        this.b = "SpecialResManager";
        this.e = new LinkedHashSet();
        this.f = new InterfaceC21407118jK() { // from class: X.0vBF
            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endAction ");
                AlphaVideoView alphaVideoView = this.LIZ.c;
                if (alphaVideoView != null) {
                    numValueOf = Integer.valueOf(alphaVideoView.getDuration());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("");
                StringBuilderCache.release(sb);
                this.LIZ.LIZJ(false);
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startAction ");
                AlphaVideoView alphaVideoView = this.LIZ.c;
                if (alphaVideoView != null) {
                    numValueOf = Integer.valueOf(alphaVideoView.getDuration());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("");
                StringBuilderCache.release(sb);
            }
        };
        this.g = new InterfaceC21406918jI() { // from class: X.0vBT
            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z) {
                Intrinsics.checkNotNullParameter(playerType, "playerType");
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception e, String player) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }
        };
    }
}

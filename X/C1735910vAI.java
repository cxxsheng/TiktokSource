package X;

import Y.ACallableS421S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.alphaplayer.AlphaVideoView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1735910vAI extends ExViewStub implements InterfaceC1725340utF<InterfaceC1726320uup> {
    public final LifecycleOwner a;
    public final String b;
    public AlphaVideoView c;
    public String d;
    public final Set<InterfaceC569380MEr> e;
    public boolean f;
    public final String g;
    public final C1735920vAJ h;
    public final C1736070vAY i;
    public boolean j;

    public void LIZJ() {
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d18dd;
    }

    @Override // X.InterfaceC1725340utF
    public final String getTag() {
        return this.g;
    }

    @Override // X.InterfaceC1725340utF
    public final void stop() {
        if (hasInflate()) {
            LJ(true, true);
        }
    }

    @Override // X.InterfaceC1725340utF
    public final boolean LIZIZ(InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source instanceof InterfaceC1726320uup;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        LJ(true, true);
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vAJ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vAY] */
    public C1735910vAI(LifecycleOwner owner, ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.a = owner;
        this.b = "SpecialResManager";
        this.e = new LinkedHashSet();
        this.g = "alpha";
        this.h = new InterfaceC21407118jK() { // from class: X.0vAJ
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
                this.LIZ.LJ(false, !r2.j);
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
        this.i = new InterfaceC21406918jI() { // from class: X.0vAY
            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception e, String player) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z) {
                Intrinsics.checkNotNullParameter(playerType, "playerType");
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                C1736190vAk.LIZIZ(i, i2, "ripsAlpha", playerType, errorInfo, z);
            }
        };
    }

    public final void LJ(boolean z, boolean z2) {
        C2354571GzU c2354571GzU;
        if (z2) {
            try {
                setVisibility(8);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.pla17.rip2", "stoplalpvi", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i("stopPlayAlphaVideo exception " + e);
                return;
            }
        }
        AlphaVideoView alphaVideoView = this.c;
        if (alphaVideoView != null && (c2354571GzU = alphaVideoView.b) != null) {
            c2354571GzU.LIZJ(alphaVideoView.a);
            alphaVideoView.b.release();
        }
        if (this.f) {
            this.f = false;
            Set<InterfaceC569380MEr> set = this.e;
            if (set != null) {
                Iterator<InterfaceC569380MEr> it = set.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(z);
                }
            }
        }
    }

    @Override // X.InterfaceC1725340utF
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZ(InterfaceC1726320uup t2, boolean z) {
        Boolean boolValueOf;
        int duration;
        C2354571GzU c2354571GzU;
        Intrinsics.checkNotNullParameter(t2, "t");
        this.d = t2.LIZLLL();
        this.j = z;
        tryInflate();
        setVisibility(0);
        View parentView = getParentView();
        if (parentView != null) {
            if (this.c == null) {
                this.c = (AlphaVideoView) parentView;
            }
            AlphaVideoView alphaVideoView = this.c;
            if (alphaVideoView != null) {
                Context context = alphaVideoView.getContext();
                if (context == null) {
                    context = C1740710vI2.LIZJ();
                }
                alphaVideoView.LIZ(context, this.a, this.h, this.i);
            }
            AlphaVideoView alphaVideoView2 = this.c;
            if (alphaVideoView2 != null && (c2354571GzU = alphaVideoView2.b) != null) {
                c2354571GzU.LIZ(alphaVideoView2.a);
            }
        }
        LIZJ();
        AlphaVideoView alphaVideoView3 = this.c;
        if (alphaVideoView3 != null) {
            boolValueOf = Boolean.valueOf(alphaVideoView3.LIZIZ(this.d, z));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            this.f = true;
            Set<InterfaceC569380MEr> set = this.e;
            if (set != null) {
                for (InterfaceC569380MEr interfaceC569380MEr : set) {
                    AlphaVideoView alphaVideoView4 = this.c;
                    if (alphaVideoView4 != null) {
                        duration = alphaVideoView4.getDuration();
                    } else {
                        duration = 0;
                    }
                    interfaceC569380MEr.LIZ(t2, duration);
                }
            }
            if (DanmuEmojiSetting.LIZ().getSwitch() != 0) {
                Task.call(new ACallableS421S0100000_34(t2, 54), ThreadPoolHelper.getIOExecutor());
                return;
            }
            return;
        }
        Set<InterfaceC569380MEr> set2 = this.e;
        if (set2 != null) {
            Iterator<InterfaceC569380MEr> it = set2.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(t2);
            }
        }
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}

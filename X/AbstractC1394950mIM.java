package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.aweme.toolbar.ToolbarShowAutoMobEnable;
import com.ss.android.ugc.aweme.toolbar.ToolbarShowAutoMobRatio;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0mIM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1394950mIM extends Scene {
    public final C0UCM a;
    public final C0RE3 b;
    public final Map<C0RDW, Job> c;
    public final int d;

    public abstract void LLJJJIL(boolean z);

    public abstract void LLJLIL(int i);

    public abstract void LLJLLIL(int i);

    public abstract void LLJZIJLIL(int i, boolean z);

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        for (Job job : ((LinkedHashMap) this.c).values()) {
            if (job.isActive()) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    public final void LLJJIJIIJIL(int i) {
        InterfaceC691220QxB interfaceC691220QxB = this.b.LJFF.LIZIZ;
        if (interfaceC691220QxB != null) {
            interfaceC691220QxB.LIZJ(i);
        }
    }

    public final void LLJLLL(C0RDW c0rdw) {
        List<AbsToolbarItemConfiguration> allConfigs;
        if (c0rdw == null) {
            InterfaceC1394960mIN interfaceC1394960mIN = this.b.LJFF.LIZ;
            if (interfaceC1394960mIN != null && (allConfigs = interfaceC1394960mIN.getAllConfigs()) != null) {
                Iterator<T> it = allConfigs.iterator();
                while (it.hasNext()) {
                    LLJLLL(((AbsToolbarItemConfiguration) it.next()).LJJIJIL());
                }
                return;
            }
            return;
        }
        LLJJL(this, true, c0rdw, null, 4);
    }

    public AbstractC1394950mIM(C0UCM toolbarApi, C0RE3 componentConfig) {
        Intrinsics.checkNotNullParameter(toolbarApi, "toolbarApi");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.a = toolbarApi;
        this.b = componentConfig;
        new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = R.id.hfo;
    }

    public static final boolean LLJJJ(View view, AbsToolbarItemConfiguration absToolbarItemConfiguration, AbstractC1394950mIM abstractC1394950mIM) {
        abstractC1394950mIM.getClass();
        if (ViewCompat.isAttachedToWindow(view) && view.getVisibility() == 0) {
            if (view.getLocalVisibleRect(new Rect()) && ((Math.abs(r2.right * r2.bottom) * 1.0f) / (view.getWidth() * view.getHeight())) * 1.0f >= ((Number) ToolbarShowAutoMobRatio.LIZ.getValue()).floatValue()) {
                Object tag = view.getTag(abstractC1394950mIM.d);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(tag, bool)) {
                    if (absToolbarItemConfiguration != null) {
                        absToolbarItemConfiguration.LJIILIIL();
                    }
                    view.setTag(abstractC1394950mIM.d, bool);
                    return true;
                }
            }
        }
        return false;
    }

    public final void LLJJIJIL(C1395010mIS c1395010mIS, final AbsToolbarItemConfiguration absToolbarItemConfiguration, final View view) {
        CharSequence charSequence;
        C0RDW c0rdwLJJIJIL;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!((Boolean) ToolbarShowAutoMobEnable.LIZ.getValue()).booleanValue()) {
            return;
        }
        ToolbarSection section = null;
        if (c1395010mIS != null && (charSequence = c1395010mIS.f) != null && charSequence.length() != 0) {
            if (absToolbarItemConfiguration != null && (c0rdwLJJIJIL = absToolbarItemConfiguration.LJJIJIL()) != null) {
                section = c0rdwLJJIJIL.getSection();
            }
            if (section == ToolbarSection.SECTION_PERMANENT) {
                absToolbarItemConfiguration.LJIILIIL();
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(view.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0mIQ
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        if (AbstractC1394950mIM.LLJJJ(view, absToolbarItemConfiguration, this)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(view.getViewTreeObserver(), this);
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0mIP
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        if (AbstractC1394950mIM.LLJJJ(view, absToolbarItemConfiguration, this)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLJJL(AbstractC1394950mIM abstractC1394950mIM, boolean z, C0RDW c0rdw, Long l, int i) {
        AbsToolbarItemConfiguration absToolbarItemConfigurationLJIIJJI;
        float fFloatValue;
        List<AbsToolbarItemConfiguration> allConfigs;
        if ((i & 2) != 0) {
            c0rdw = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        if (!z) {
            abstractC1394950mIM.getClass();
            return;
        }
        if (c0rdw == null) {
            InterfaceC1394960mIN interfaceC1394960mIN = abstractC1394950mIM.b.LJFF.LIZ;
            if (interfaceC1394960mIN == null || (allConfigs = interfaceC1394960mIN.getAllConfigs()) == null) {
                return;
            }
            Iterator<T> it = allConfigs.iterator();
            while (it.hasNext()) {
                LLJJL(abstractC1394950mIM, z, ((AbsToolbarItemConfiguration) it.next()).LJJIJIL(), l, 8);
            }
            return;
        }
        InterfaceC1394960mIN interfaceC1394960mIN2 = abstractC1394950mIM.b.LJFF.LIZ;
        if (interfaceC1394960mIN2 == null || (absToolbarItemConfigurationLJIIJJI = interfaceC1394960mIN2.LJIIJJI(c0rdw)) == null) {
            return;
        }
        Float fLJJIIJZLJL = absToolbarItemConfigurationLJIIJJI.LJJIIJZLJL();
        if (fLJJIIJZLJL != null) {
            fFloatValue = fLJJIIJZLJL.floatValue();
        } else {
            Integer num = (Integer) absToolbarItemConfigurationLJIIJJI.b.getValue();
            if (num != null && num.intValue() == 0) {
                fFloatValue = 0.5f;
            } else {
                fFloatValue = 1.0f;
            }
        }
        abstractC1394950mIM.a.J71(c0rdw, fFloatValue);
    }
}

package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.utils.TabDataHelper;
import com.bytedance.android.livesdk.dsl.recyclerview.SingleDSLViewHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ase, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956170ase extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public TabDataHelper a;
    public C956040asR c;
    public final C956190asg b = new C956190asg();
    public final List<InterfaceC956270aso> d = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        this.b.getClass();
        if (holder instanceof AbstractC956220asj) {
            AbstractC956220asj abstractC956220asj = (AbstractC956220asj) holder;
            C956180asf c956180asf = abstractC956220asj.a;
            if (c956180asf != null) {
                c956180asf.LIZLLL = null;
            }
            abstractC956220asj.a = null;
            abstractC956220asj.onRecycleViewHolder();
        }
    }

    public final void setData(List<? extends InterfaceC956270aso> tabData) {
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(tabData);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int iLLLLIL = LLLLIL((InterfaceC956270aso) ((ArrayList) this.d).get(i));
        if (iLLLLIL != -1) {
            return iLLLLIL;
        }
        return ((InterfaceC956270aso) ((ArrayList) this.d).get(i)).getItemType();
    }

    public final int LLLLIL(InterfaceC956270aso item) {
        C956180asf c956180asf;
        Long l;
        Intrinsics.checkNotNullParameter(item, "item");
        C956190asg c956190asg = this.b;
        c956190asg.getClass();
        if ((item instanceof C956180asf) && (c956180asf = (C956180asf) item) != null && (l = c956180asf.LJ) != null) {
            long jLongValue = l.longValue();
            if (jLongValue != -1) {
                Integer numValueOf = c956190asg.LIZIZ.get(Long.valueOf(jLongValue));
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(c956190asg.LIZ.LIZ.addAndGet(1));
                    c956190asg.LIZIZ.put(Long.valueOf(jLongValue), numValueOf);
                }
                return numValueOf.intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C956120asZ c956120asZ;
        Object objValueOf;
        C956180asf c956180asf;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.c != null) {
            C956190asg c956190asg = this.b;
            InterfaceC956270aso interfaceC956270aso = (InterfaceC956270aso) ((ArrayList) this.d).get(i);
            c956190asg.getClass();
            try {
                if ((holder instanceof AbstractC956220asj) && (interfaceC956270aso instanceof C956180asf) && (c956180asf = (C956180asf) interfaceC956270aso) != null) {
                    c956180asf.LJI = i;
                    AbstractC956220asj abstractC956220asj = (AbstractC956220asj) holder;
                    abstractC956220asj.getClass();
                    C956180asf c956180asf2 = abstractC956220asj.a;
                    if (c956180asf2 != null) {
                        c956180asf2.LIZLLL = null;
                    }
                    abstractC956220asj.a = c956180asf;
                    c956180asf.LIZLLL = null;
                    c956180asf.LIZLLL = new WeakReference<>(abstractC956220asj);
                    abstractC956220asj.h2(c956180asf, false);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.dsl.rec8.dsl9", "bivhol", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = new StringBuilder("bind data error. ");
                if (interfaceC956270aso != null) {
                    objValueOf = Integer.valueOf(interfaceC956270aso.getItemType());
                } else {
                    objValueOf = "null";
                }
                sb.append(objValueOf);
                ALogger.e("DSLAdapterHelper", sb.toString());
            }
        }
        if (holder instanceof C1433205cV) {
            C1433205cV c1433205cV = (C1433205cV) holder;
            Object obj = ((ArrayList) this.d).get(i);
            if (obj instanceof C956120asZ) {
                c956120asZ = (C956120asZ) obj;
            } else {
                c956120asZ = null;
            }
            TabDataHelper tabDataHelper = this.a;
            c1433205cV.getClass();
            if (c956120asZ != null) {
                if (c956120asZ.LIZJ) {
                    TextView textView = c1433205cV.c;
                    if (textView != null) {
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b087));
                    }
                    ImageView imageView = c1433205cV.d;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1433205cV.a, null);
                    return;
                }
                TextView textView2 = c1433205cV.c;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b088));
                }
                ImageView imageView2 = c1433205cV.d;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1433205cV.a, new ACListenerS16S0200000_2(c1433205cV, tabDataHelper, 92));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C956040asR c956040asR = this.c;
        if (c956040asR != null) {
            this.b.getClass();
            C956230ask c956230askLIZ = c956040asR.LIZJ.LIZ(i);
            if (c956230askLIZ != null) {
                return new SingleDSLViewHolder(c956230askLIZ, c956040asR);
            }
        }
        if (i == -100) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4060, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1433205cV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == -101) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4061, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0asm
                public final View a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "spaceView");
                    this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                }
            };
        }
        final TextView textView = new TextView(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(50)));
        textView.setGravity(16);
        textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56141567"));
        return new RecyclerView.ViewHolder(textView) { // from class: X.0asi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(textView);
                Intrinsics.checkNotNullParameter(textView, "mItemView");
            }
        };
    }
}

package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R2Z, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R2Z extends RecyclerView.Adapter<C693510R2c> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final FragmentActivity a;
    public final ObjectContainer b;
    public List<C693520R2d> c;
    public Function1<? super Integer, Unit> d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C693520R2d> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R2Z.class, "themeViewModel", "getThemeViewModel()Lcom/ss/android/ugc/aweme/shortvideo/dylite/theme/ThemeTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public final void LLLLIL(int i) {
        boolean z;
        List<C693520R2d> list = this.c;
        if (list != null) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C693520R2d c693520R2d = (C693520R2d) obj;
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                c693520R2d.LIZJ = z;
                i2 = i3;
            }
        }
    }

    public C0R2Z(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        C680170QfM.LIZ(diContainer, C0R2M.class);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4457, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C693510R2c(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C693520R2d c693520R2d;
        C693520R2d c693520R2d2;
        EffectCategoryModel effectCategoryModel;
        C693510R2c holder = (C693510R2c) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C693520R2d> list = this.c;
        String name = null;
        if (list != null) {
            c693520R2d = list.get(i);
        } else {
            c693520R2d = null;
        }
        TextView textView = holder.a;
        List<C693520R2d> list2 = this.c;
        if (list2 != null && (c693520R2d2 = list2.get(i)) != null && (effectCategoryModel = c693520R2d2.LIZ) != null) {
            name = effectCategoryModel.getName();
        }
        textView.setText(name);
        if (c693520R2d != null && !c693520R2d.LIZJ) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f061bb1));
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f06171b));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 49));
    }
}

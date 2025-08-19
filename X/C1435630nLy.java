package X;

import Y.ACListenerS9S0101000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435630nLy extends RecyclerView.Adapter<C1435640nLz> {
    public final int a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public final List<C1435620nLx> c;
    public final Context d;
    public int e;
    public final InterfaceC2163808Sz f;
    public final boolean g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), this.a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1435640nLz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final boolean z;
        int i2;
        ImageModel imageModel;
        List<String> listLIZIZ;
        final C1435640nLz holder = (C1435640nLz) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1435620nLx c1435620nLx = (C1435620nLx) ((ArrayList) this.c).get(i);
        String str = c1435620nLx.LIZIZ;
        C1484910odS c1484910odS = c1435620nLx.LIZJ;
        if (i == this.e) {
            z = true;
        } else {
            z = false;
        }
        View view = holder.a;
        if (z) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        view.setVisibility(i2);
        if (z) {
            holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f061eec));
        } else {
            holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f061eed));
        }
        if (c1484910odS.LIZ() != null && (listLIZIZ = c1484910odS.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
            imageModel = new ImageModel();
            imageModel.setUri(c1484910odS.LIZ());
            imageModel.setUrls(c1484910odS.LIZIZ());
        } else {
            imageModel = new ImageModel();
            imageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf("https://lf9-effect-302.byteeffecttos.com/obj/ies.fe.effect/33c2f82e844b18d9255431322385bdb7"));
        }
        ImageLoader.LJIIJJI(holder.b, imageModel);
        holder.c.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0101000_4(i, this, 11));
        LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.0nNy
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(true);
                info.setClassName(RadioButton.class.getName());
                info.setChecked(z);
                info.setContentDescription(holder.c.getText());
            }
        });
    }

    public C1435630nLy(Context context, C1435570nLs c1435570nLs, C1435660nM1 template, LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(type, "type");
        this.c = new ArrayList();
        this.g = true;
        this.d = context;
        this.b = type;
        Integer numLIZ = InterfaceC1432320nGd.LJFF.LIZ(type);
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        this.e = numLIZ.intValue();
        this.f = c1435570nLs;
        int i = template.LIZ;
        this.a = i == -1 ? R.layout.__res_0x7f0d3b1c : i;
    }
}

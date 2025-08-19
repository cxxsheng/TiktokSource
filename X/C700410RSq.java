package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700410RSq extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0RUW, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ShortVideoContext a;
    public final C0GU1 b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public List<? extends StickerWrapper> e;
    public int f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C700410RSq.class, "recordDuetApiComponent", "getRecordDuetApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/duet/RecordDuetApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        ShortVideoContext shortVideoContext = this.a;
        int i2 = C0RUZ.g;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d029b, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0RUZ(shortVideoContext, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C0RUZ c0ruz = (C0RUZ) viewHolder;
        StickerWrapper stickerWrapper = this.e.get(i);
        int i2 = 1;
        if (i == this.f) {
            z = true;
        } else {
            z = false;
        }
        c0ruz.getClass();
        Intrinsics.checkNotNullParameter(stickerWrapper, "stickerWrapper");
        c0ruz.f = stickerWrapper;
        Effect effect = stickerWrapper.a;
        if (effect != null) {
            C0GU1 c0gu1 = c0ruz.c;
            int i3 = 3;
            if (c0gu1 != null) {
                if (!StickerFileFunctions.checkEffectDownloaded(effect, c0gu1)) {
                    i2 = 3;
                }
                i3 = i2;
            }
            stickerWrapper.c = i3;
            EffectResourceStickerView effectResourceStickerView = c0ruz.e;
            if (effectResourceStickerView != null) {
                effectResourceStickerView.LJIILL(i3, stickerWrapper.e);
            }
            String str = stickerWrapper.a.getIconUrl().getUrlList().get(0);
            EffectResourceStickerView effectResourceStickerView2 = c0ruz.e;
            if (effectResourceStickerView2 != null) {
                C1369740ldh.LIZJ(effectResourceStickerView2, str);
            }
            EffectResourceStickerView effectResourceStickerView3 = c0ruz.e;
            if (effectResourceStickerView3 != null) {
                C1369740ldh.LJI(effectResourceStickerView3, false);
            }
            EffectResourceStickerView effectResourceStickerView4 = c0ruz.e;
            if (effectResourceStickerView4 != null) {
                effectResourceStickerView4.setText(stickerWrapper.a.getName());
            }
            if (z) {
                c0ruz.h2(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0RUW
    public final void LJIILLIIL(int i, boolean z) {
        String strLIZJ;
        int i2 = this.f;
        if (i != i2) {
            notifyItemChanged(i2, Boolean.FALSE);
            this.f = i;
        }
        if (z) {
            Effect effect = this.e.get(i).a;
            Intrinsics.checkNotNullExpressionValue(effect, "getEffect(...)");
            C0CXF c0cxfLIZJ = C700440RSt.LIZJ(effect);
            if (c0cxfLIZJ == null || (strLIZJ = c0cxfLIZJ.LIZJ()) == null) {
                strLIZJ = "";
            }
            CreativeMonitorExperiment.LJII("select_duet_layout", new ALambdaS141S1100000_16(this, strLIZJ, 19));
        }
        int iLJJIZ = 0;
        InterfaceC700400RSp interfaceC700400RSp = (InterfaceC700400RSp) this.d.getValue(this, g[0]);
        interfaceC700400RSp.bg1(C0RT9.LIZ(this.e.get(i).a.getIconUrl()));
        int iLIZ = C700440RSt.LIZ(this.e.get(i).a);
        Effect effect2 = this.e.get(i).a;
        if (effect2 != null) {
            iLJJIZ = C0RQX.LJJIZ(effect2);
        }
        interfaceC700400RSp.mz0(iLIZ, iLJJIZ, i);
        Effect effect3 = this.e.get(i).a;
        Intrinsics.checkNotNullExpressionValue(effect3, "getEffect(...)");
        interfaceC700400RSp.LT(effect3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        EffectResourceStickerView effectResourceStickerView = ((C0RUZ) holder).e;
        if (effectResourceStickerView == null) {
            return;
        }
        C1369740ldh.LJI(effectResourceStickerView, zBooleanValue);
    }

    public C700410RSq(AppCompatActivity context, ShortVideoContext shortVideoContext, C0GU1 effectPlatform, ObjectContainer diContainer) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = shortVideoContext;
        this.b = effectPlatform;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC700400RSp.class);
        this.e = new ArrayList();
        if (C700480RSx.LIZIZ) {
            i = C700480RSx.LIZJ;
        } else {
            i = 0;
        }
        this.f = i;
    }
}

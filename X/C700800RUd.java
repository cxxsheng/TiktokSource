package X;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700800RUd extends AbstractC741320Svn<C700790RUc> {
    public static final /* synthetic */ int g = 0;
    public String d;
    public InterfaceC678890QdI e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<EffectModel> list = this.b;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public final int LLLLLIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<EffectModel> list = this.b;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<EffectModel> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().key);
        }
        return arrayList.indexOf(effect.getEffectId());
    }

    public final void LLLLLILLIL(String str) {
        this.d = str;
        if (str == null) {
            int i = this.f;
            if (i != -1) {
                this.f = -1;
                notifyItemChanged(i);
                return;
            }
            return;
        }
        int i2 = 0;
        this.f = 0;
        int size = ((ArrayList) this.b).size();
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (Intrinsics.areEqual(((EffectModel) ((ArrayList) this.b).get(i2)).key, this.d)) {
                this.f = i2;
                break;
            }
            i2++;
        }
        notifyItemChanged(this.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C700800RUd(StyleRecyclerView recyclerView, InterfaceC741310Svm interfaceC741310Svm) {
        super(interfaceC741310Svm);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e6d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C700790RUc(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C700790RUc holder = (C700790RUc) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int iLLLLIL = LLLLIL(i);
        EffectModel effectModel = (EffectModel) ((ArrayList) holder.f.b).get(i);
        String str = effectModel.iconUrl;
        if (str != null && !Intrinsics.areEqual(str, holder.d)) {
            EffectResourceStickerView effectResourceStickerView = holder.a;
            if (effectResourceStickerView != null) {
                String iconUrl = effectModel.iconUrl;
                Intrinsics.checkNotNullExpressionValue(iconUrl, "iconUrl");
                C1369740ldh.LIZIZ(effectResourceStickerView, iconUrl, Bitmap.Config.ARGB_8888);
            }
            String iconUrl2 = effectModel.iconUrl;
            Intrinsics.checkNotNullExpressionValue(iconUrl2, "iconUrl");
            char[] charArray = iconUrl2.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            holder.d = new String(charArray);
        }
        EffectResourceStickerView effectResourceStickerView2 = holder.a;
        if (effectResourceStickerView2 != null) {
            effectResourceStickerView2.setText(effectModel.name);
        }
        EffectResourceStickerView effectResourceStickerView3 = holder.a;
        if (effectResourceStickerView3 != null) {
            if (i == holder.f.f) {
                z = true;
            } else {
                z = false;
            }
            C1369740ldh.LJI(effectResourceStickerView3, z);
        }
        if (holder.e != iLLLLIL) {
            holder.e = iLLLLIL;
            if (iLLLLIL != 2) {
                if (iLLLLIL != 4) {
                    if (iLLLLIL != 8) {
                        if (iLLLLIL != 16) {
                            if (iLLLLIL == 32) {
                                holder.b.setVisibility(0);
                                holder.h2();
                                return;
                            }
                            return;
                        }
                        holder.h2();
                        holder.b.setVisibility(8);
                        return;
                    }
                    holder.b.setVisibility(0);
                    holder.b.setImageResource(R.drawable.__res_0x7f080657);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.b, "rotation", 0.0f, 360.0f);
                    holder.c = objectAnimatorOfFloat;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    objectAnimatorOfFloat.setDuration(800L);
                    ObjectAnimator objectAnimator = holder.c;
                    Intrinsics.checkNotNull(objectAnimator);
                    objectAnimator.setRepeatMode(1);
                    ObjectAnimator objectAnimator2 = holder.c;
                    Intrinsics.checkNotNull(objectAnimator2);
                    objectAnimator2.setRepeatCount(-1);
                    ObjectAnimator objectAnimator3 = holder.c;
                    Intrinsics.checkNotNull(objectAnimator3);
                    objectAnimator3.start();
                    return;
                }
                holder.b.setVisibility(8);
                return;
            }
            holder.h2();
            holder.b.setVisibility(0);
        }
    }
}

package X;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Sw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741470Sw2 extends AbstractC741320Svn<C741530Sw8> {
    public InterfaceC741340Svp d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<EffectModel> list = this.b;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    public C741470Sw2(InterfaceC741310Svm interfaceC741310Svm) {
        super(interfaceC741310Svm);
        this.e = -1;
    }

    public final void LLLLLIL(EffectPointModel effectPointModel) {
        if (effectPointModel == null) {
            int i = this.e;
            if (i != -1) {
                this.e = -1;
                notifyItemChanged(i);
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= ((ArrayList) this.b).size()) {
                break;
            }
            if (((EffectModel) ((ArrayList) this.b).get(i2)).key.equals(effectPointModel.getKey())) {
                this.e = i2;
                break;
            }
            i2++;
        }
        notifyItemChanged(this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C741530Sw8(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) viewGroup.getContext().getSystemService("layout_inflater"), R.layout.__res_0x7f0d1e8a, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C741530Sw8 c741530Sw8 = (C741530Sw8) viewHolder;
        int iLLLLIL = LLLLIL(i);
        EffectModel effectModel = (EffectModel) ((ArrayList) c741530Sw8.e.b).get(i);
        if (effectModel != null) {
            C1369740ldh.LIZJ(c741530Sw8.a, effectModel.iconUrl);
            c741530Sw8.a.setText(effectModel.name);
            EffectResourceStickerView effectResourceStickerView = c741530Sw8.a;
            if (i == c741530Sw8.e.e) {
                z = true;
            } else {
                z = false;
            }
            C1369740ldh.LJI(effectResourceStickerView, z);
            if (c741530Sw8.d != iLLLLIL) {
                c741530Sw8.d = iLLLLIL;
                if (iLLLLIL != 2) {
                    if (iLLLLIL != 4) {
                        if (iLLLLIL != 8) {
                            if (iLLLLIL != 16) {
                                if (iLLLLIL == 32) {
                                    c741530Sw8.b.setVisibility(0);
                                    c741530Sw8.h2();
                                    return;
                                }
                                return;
                            }
                            c741530Sw8.h2();
                            c741530Sw8.b.setVisibility(8);
                            return;
                        }
                        c741530Sw8.b.setVisibility(0);
                        c741530Sw8.b.setImageResource(R.drawable.__res_0x7f080657);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c741530Sw8.b, "rotation", 0.0f, 360.0f);
                        c741530Sw8.c = objectAnimatorOfFloat;
                        objectAnimatorOfFloat.setDuration(800L);
                        c741530Sw8.c.setRepeatMode(1);
                        c741530Sw8.c.setRepeatCount(-1);
                        c741530Sw8.c.setInterpolator(new LinearInterpolator());
                        c741530Sw8.c.start();
                        return;
                    }
                    c741530Sw8.b.setVisibility(8);
                    return;
                }
                c741530Sw8.h2();
                c741530Sw8.b.setVisibility(0);
            }
        }
    }
}

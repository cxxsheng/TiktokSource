package X;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BT, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10BT extends RecyclerView.Adapter<C10BY> {
    public final C19244910Aq a;
    public final int b;
    public final int c;

    public int LLLLIL() {
        return this.c;
    }

    public final void LLLLJI() {
        Object objLIZJ;
        String strLIZLLL;
        C19244810Ap c19244810Ap;
        String strLIZ = C19243510Ac.LIZ(this.a.LJIIIIZZ());
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ArrayList<C19244810Ap> arrayListLIZJ = this.a.LIZJ();
            String strLJ = null;
            if (arrayListLIZJ != null && (c19244810Ap = arrayListLIZJ.get(i)) != null) {
                objLIZJ = c19244810Ap.LIZJ();
            } else {
                objLIZJ = null;
            }
            C19245910Ba c19245910Ba = (C19245910Ba) objLIZJ;
            if (c19245910Ba != null) {
                strLIZLLL = c19245910Ba.LIZLLL();
                strLJ = c19245910Ba.LJ();
            } else {
                strLIZLLL = null;
            }
            C19248510Ca.LIZLLL(strLIZ, strLIZLLL, strLJ);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Integer numLIZJ;
        C19243410Ab c19243410AbLJI = this.a.LJI();
        int size = 0;
        if (c19243410AbLJI != null && (numLIZJ = c19243410AbLJI.LIZJ()) != null && numLIZJ.intValue() > 0) {
            int iIntValue = numLIZJ.intValue();
            ArrayList<C19244810Ap> arrayListLIZJ = this.a.LIZJ();
            if (arrayListLIZJ != null) {
                size = arrayListLIZJ.size();
            }
            return Math.min(size, iIntValue * this.b);
        }
        ArrayList<C19244810Ap> arrayListLIZJ2 = this.a.LIZJ();
        if (arrayListLIZJ2 == null) {
            return 0;
        }
        return arrayListLIZJ2.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ArrayList<C19244810Ap> arrayListLIZJ;
        ArrayList<C19244810Ap> arrayListLIZJ2;
        C19244810Ap c19244810Ap;
        if (i < 0 || (arrayListLIZJ = this.a.LIZJ()) == null || i >= arrayListLIZJ.size() || (arrayListLIZJ2 = this.a.LIZJ()) == null || (c19244810Ap = arrayListLIZJ2.get(i)) == null) {
            return 100;
        }
        return c19244810Ap.LJ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 101:
                return new C10BX(parent);
            case 102:
                return new C10BY(parent) { // from class: X.10Be
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parent, R.layout.__res_0x7f0d206c);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                    }
                };
            case 103:
                return new C10BY(parent) { // from class: X.10BZ
                    public static final HashMap<String, Integer> h = new HashMap<>();
                    public final TextView g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parent, R.layout.__res_0x7f0d206e);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svh);
                    }

                    @Override // X.C10BY
                    public final void h2(C19246010Bb c19246010Bb) {
                        C19245910Ba c19245910Ba;
                        String strLIZ;
                        Integer numValueOf;
                        C19244810Ap c19244810Ap = c19246010Bb.LIZ;
                        Object objLIZJ = null;
                        if (c19244810Ap != null) {
                            objLIZJ = c19244810Ap.LIZJ();
                        }
                        if (objLIZJ != null && !(objLIZJ instanceof C19245910Ba)) {
                            return;
                        }
                        super.h2(c19246010Bb);
                        C19244810Ap c19244810Ap2 = c19246010Bb.LIZ;
                        if (c19244810Ap2 != null && (c19245910Ba = (C19245910Ba) c19244810Ap2.LIZJ()) != null && (strLIZ = c19245910Ba.LIZ()) != null && strLIZ.length() > 0) {
                            this.g.setVisibility(0);
                            this.g.setText(c19245910Ba.LIZ());
                            String strLIZIZ = c19245910Ba.LIZIZ();
                            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                                try {
                                    GradientDrawable gradientDrawable = (GradientDrawable) this.g.getBackground();
                                    HashMap<String, Integer> map = h;
                                    if (map.containsKey(strLIZIZ)) {
                                        numValueOf = map.get(strLIZIZ);
                                        if (numValueOf == null) {
                                            return;
                                        }
                                    } else {
                                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ));
                                        map.put(strLIZIZ, Integer.valueOf(numValueOf.intValue()));
                                    }
                                    if (gradientDrawable != null) {
                                        gradientDrawable.mutate();
                                        gradientDrawable.setColor(numValueOf.intValue());
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.vie.min167", "sed", "java/lang/Exception", ProfileManager.VERSION);
                                    e.getMessage();
                                    C109X.LIZJ("MiniGameBigCoverVH", e);
                                    return;
                                }
                            }
                            return;
                        }
                        this.g.setVisibility(8);
                    }

                    @Override // X.C10BY
                    public final void i2(int i2, int i3) {
                        this.itemView.getLayoutParams().width = i2;
                        SmartImageView smartImageView = this.d;
                        if (smartImageView != null) {
                            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = i2;
                            }
                            smartImageView.getLayoutParams().height = i3;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, smartImageView.getLayoutParams());
                        }
                    }
                };
            default:
                return new C10BY(parent) { // from class: X.10Bf
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parent, R.layout.__res_0x7f0d2073);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                    }
                };
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C10BY holder, int i) {
        Integer numValueOf;
        String jSONString;
        ArrayList<C19244810Ap> arrayListLIZJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder position=");
        sb.append(i);
        sb.append(", size=");
        ArrayList<C19244810Ap> arrayListLIZJ2 = this.a.LIZJ();
        C19244810Ap c19244810Ap = null;
        if (arrayListLIZJ2 != null) {
            numValueOf = Integer.valueOf(arrayListLIZJ2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", cardList=");
        ArrayList<C19244810Ap> arrayListLIZJ3 = this.a.LIZJ();
        if (arrayListLIZJ3 != null) {
            jSONString = FormatExtensionKtKt.toJSONString(arrayListLIZJ3);
        } else {
            jSONString = null;
        }
        sb.append(jSONString);
        C109X.LIZ("ChannelCardItemAdapter", StringBuilderCache.release(sb));
        if (i >= 0 && (arrayListLIZJ = this.a.LIZJ()) != null && i < arrayListLIZJ.size()) {
            ArrayList<C19244810Ap> arrayListLIZJ4 = this.a.LIZJ();
            if (arrayListLIZJ4 != null) {
                c19244810Ap = arrayListLIZJ4.get(i);
            }
            Intrinsics.checkNotNull(c19244810Ap);
            holder.h2(new C19246010Bb(c19244810Ap, C19243510Ac.LIZ(this.a.LJIIIIZZ()), LLLLIL()));
        }
    }

    public C10BT(C19244910Aq section, int i, int i2) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.a = section;
        this.b = i;
        this.c = i2;
    }
}

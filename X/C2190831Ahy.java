package X;

import Y.ATListenerS650S0100000_46;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.radio.DuxRadio;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190831Ahy extends BaseAdapter<C2190641Ahf> implements InterfaceC2191001AiF {
    public InterfaceC2190951AiA A;
    public boolean B;
    public InterfaceC2190961AiB x;
    public RecyclerView.ViewHolder y;
    public InterfaceC2190991AiE z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 2022;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // X.InterfaceC2191001AiF
    public final void LJIJI(int i, int i2) {
        C559490LqC.LIZIZ(30L);
        List<T> list = this.mItems;
        if (list != 0) {
            Object objRemove = list.remove(i);
            Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
            this.mItems.add(i2, objRemove);
            notifyItemMoved(i, i2);
            this.B = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2421, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C2190841Ahz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.z, this.A);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<T> list;
        final C2190641Ahf c2190641Ahf;
        ViewOutlineProvider viewOutlineProvider;
        if ((viewHolder instanceof C2190841Ahz) && (list = this.mItems) != 0 && (c2190641Ahf = (C2190641Ahf) list.get(i)) != null) {
            final C2190841Ahz c2190841Ahz = (C2190841Ahz) viewHolder;
            c2190841Ahz.getClass();
            c2190641Ahf.LIZIZ.getId();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2190841Ahz.itemView, new DebounceOnClickListener() { // from class: X.1Ai4
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    C2190841Ahz c2190841Ahz2 = c2190841Ahz;
                    DuxRadio duxRadio = c2190841Ahz2.e;
                    if (duxRadio != null) {
                        C2190641Ahf c2190641Ahf2 = c2190641Ahf;
                        InterfaceC2190951AiA interfaceC2190951AiA = c2190841Ahz2.c;
                        if (interfaceC2190951AiA != null) {
                            duxRadio.isChecked();
                            interfaceC2190951AiA.l4(c2190641Ahf2);
                        }
                        duxRadio.setChecked(!duxRadio.isChecked());
                        duxRadio.invalidate();
                    }
                }
            });
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2190841Ahz.itemView, R.id.mwx);
            c2190841Ahz.d = imageView;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08454a);
            }
            ImageView imageView2 = c2190841Ahz.d;
            if (imageView2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView2, new ATListenerS650S0100000_46(c2190841Ahz, 7));
            }
            ImageView imageView3 = c2190841Ahz.d;
            if (imageView3 != null) {
                InterfaceC2190951AiA interfaceC2190951AiA = c2190841Ahz.c;
                int i2 = 0;
                if (interfaceC2190951AiA != null && !interfaceC2190951AiA.p7()) {
                    i2 = 8;
                }
                imageView3.setVisibility(i2);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2190841Ahz.itemView, R.id._3g9_res_0x7f0abf79);
            if (textView != null) {
                textView.setText(c2190641Ahf.LIZ.LIZ);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2190841Ahz.itemView, R.id._3g8_res_0x7f0abf78);
            if (textView2 != null) {
                textView2.setText(c2190641Ahf.LIZ.LIZIZ);
            }
            DuxRadio duxRadio = (DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2190841Ahz.itemView, R.id.c9r);
            c2190841Ahz.e = duxRadio;
            if (duxRadio != null) {
                duxRadio.setChecked(c2190641Ahf.LIZ.LIZLLL);
            }
            View view = c2190841Ahz.itemView;
            if (!TiktokSkinHelper.isNightMode()) {
                viewOutlineProvider = new ViewOutlineProvider() { // from class: X.0Ws8
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        Drawable background;
                        if (view2 != null) {
                            background = view2.getBackground();
                        } else {
                            background = null;
                        }
                        if (background != null) {
                            if (outline != null) {
                                background.getOutline(outline);
                                outline.setAlpha(0.5f);
                                return;
                            }
                            return;
                        }
                        if (outline == null) {
                            return;
                        }
                        Intrinsics.checkNotNull(view2);
                        outline.setRect(0, 0, view2.getWidth(), view2.getHeight());
                        outline.setAlpha(0.5f);
                    }
                };
            } else {
                viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
            }
            view.setOutlineProvider(viewOutlineProvider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C2190641Ahf c2190641Ahf;
        C2190841Ahz c2190841Ahz;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((holder instanceof C2190841Ahz) && payloads.size() == 1) {
            if (Intrinsics.areEqual(String.valueOf(payloads.get(0)), "PAYLOAD_CHECKBOX")) {
                List<T> list = this.mItems;
                if (list != 0 && (c2190641Ahf = (C2190641Ahf) list.get(i)) != null && (c2190841Ahz = (C2190841Ahz) holder) != null) {
                    boolean z = c2190641Ahf.LIZ.LIZLLL;
                    DuxRadio duxRadio = c2190841Ahz.e;
                    if (duxRadio != null) {
                        duxRadio.setChecked(z);
                        return;
                    }
                    return;
                }
                return;
            }
            onBindViewHolder(holder, i);
            return;
        }
        onBindViewHolder(holder, i);
    }
}

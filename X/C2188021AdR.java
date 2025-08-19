package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188021AdR extends BaseAdapter<C2187861AdB> {
    public final InterfaceC2188061AdV x;

    public C2188021AdR(InterfaceC2188061AdV mInteraction) {
        Intrinsics.checkNotNullParameter(mInteraction, "mInteraction");
        this.x = mInteraction;
    }

    public final void LLLLZIL(C2187861AdB data) {
        String mid;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        Intrinsics.checkNotNullParameter(data, "data");
        List<T> mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        int i = 0;
        for (T t2 : mItems) {
            C2194521Anv c2194521Anv = data.LIZIZ;
            String mid2 = null;
            if (c2194521Anv != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                mid = music2.getMid();
            } else {
                mid = null;
            }
            C2194521Anv c2194521Anv2 = t2.LIZIZ;
            if (c2194521Anv2 != null && (mDMediaStruct = c2194521Anv2.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                mid2 = music.getMid();
            }
            if (Intrinsics.areEqual(mid, mid2)) {
                if (i >= 0) {
                    this.mItems.set(i, data);
                    notifyItemChanged(i);
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2406, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C2188031AdS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        String coverUrl;
        int i2;
        int i3;
        int i4;
        if (viewHolder instanceof C2188031AdS) {
            final C2188031AdS c2188031AdS = (C2188031AdS) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final C2187861AdB wrapper = (C2187861AdB) obj;
            c2188031AdS.getClass();
            Intrinsics.checkNotNullParameter(wrapper, "wrapper");
            C2194521Anv c2194521Anv = wrapper.LIZIZ;
            if (c2194521Anv != null) {
                c2188031AdS.c.setText(c2194521Anv.LJIIJJI);
                RemoteImageView remoteImageView = c2188031AdS.b;
                C2194521Anv c2194521Anv2 = wrapper.LIZIZ;
                if (c2194521Anv2 != null) {
                    coverUrl = c2194521Anv2.getCoverUrl();
                } else {
                    coverUrl = null;
                }
                FrescoHelper.bindImage(remoteImageView, coverUrl);
                String string = c2194521Anv.LJIIL;
                if (TextUtils.isEmpty(string)) {
                    string = c2188031AdS.itemView.getResources().getString(R.string.__res_0x7f1160b0);
                }
                TextView textView = c2188031AdS.d;
                if (textView != null) {
                    textView.setText(string);
                }
                TextView textView2 = c2188031AdS.e;
                if (textView2 != null) {
                    if (C2193281Alv.LIZ(c2194521Anv)) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    textView2.setVisibility(i4);
                }
                c2188031AdS.f.setText(C1103804Dh.LIZLLL(c2194521Anv.getDuration()));
                if (wrapper.LIZ) {
                    i2 = R.drawable.__res_0x7f08031d;
                } else {
                    i2 = R.drawable.__res_0x7f08031c;
                }
                c2188031AdS.h.setImageResource(i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188031AdS.h, new DebounceOnClickListener() { // from class: X.1AdT
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        c2188031AdS.a.lQ(wrapper);
                    }
                });
                if (wrapper.LIZJ) {
                    i3 = R.drawable.__res_0x7f084573;
                } else {
                    i3 = R.drawable.__res_0x7f084566;
                }
                c2188031AdS.g.setImageResource(i3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2188031AdS.itemView, new DebounceOnClickListener() { // from class: X.1AdU
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        c2188031AdS.a.G1(wrapper);
                    }
                });
            }
        }
    }
}

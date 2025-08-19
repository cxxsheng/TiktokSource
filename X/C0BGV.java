package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceStruct;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGV extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C0BGW a;
    public final ArrayList<MusicPerformanceStruct> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C0BGV(C0BGW interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b68, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BGS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        MusicPerformanceStruct musicPerformanceStruct;
        int screenWidth;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int screenWidth2;
        int iDp2px;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (i < 0 || i >= this.b.size() || (musicPerformanceStruct = this.b.get(i)) == null || !(holder instanceof C0BGS)) {
            return;
        }
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int size = this.b.size();
        if (!PadCommonServiceImpl.LIZJ().isPad()) {
            if (size == 1) {
                screenWidth2 = ScreenUtils.getScreenWidth(context);
                iDp2px = C817760Vvn.LIZJ(R.dimen.__res_0x7f07097c) * 2;
            } else {
                screenWidth2 = (ScreenUtils.getScreenWidth(context) - C817760Vvn.LIZJ(R.dimen.__res_0x7f07097c)) - C817760Vvn.LIZJ(R.dimen.__res_0x7f07097b);
                iDp2px = DuxUnitExtensionKt.dp2px(52);
            }
            screenWidth = screenWidth2 - iDp2px;
        } else if (size != 1 && size != 2) {
            if (size != 3) {
                screenWidth = C817760Vvn.LIZJ(R.dimen.__res_0x7f07097a);
            } else {
                screenWidth = (int) (ScreenUtils.getScreenWidth(context) * 0.4d);
            }
        } else {
            screenWidth = ((ScreenUtils.getScreenWidth(context) - (C817760Vvn.LIZJ(R.dimen.__res_0x7f07097c) * 2)) - (C817760Vvn.LIZJ(R.dimen.__res_0x7f07097b) * 4)) / 2;
        }
        C0BGS c0bgs = (C0BGS) holder;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bgs.itemView, new ACListenerS19S0200000_6(musicPerformanceStruct, c0bgs, 107));
        RemoteImageView remoteImageView = c0bgs.c;
        String str = "";
        if (remoteImageView != null) {
            String posterUrl = musicPerformanceStruct.getPosterUrl();
            if (posterUrl == null) {
                posterUrl = "";
            }
            remoteImageView.setImageURI(posterUrl);
        }
        DuxTextView duxTextView = c0bgs.d;
        if (duxTextView != null) {
            String title = musicPerformanceStruct.getTitle();
            if (title == null) {
                title = "";
            }
            duxTextView.setText(title);
        }
        DuxTextView duxTextView2 = c0bgs.e;
        if (duxTextView2 != null) {
            String showTime = musicPerformanceStruct.getShowTime();
            if (showTime != null) {
                str = showTime;
            }
            duxTextView2.setText(str);
        }
        View view2 = c0bgs.b;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = screenWidth;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        if (i == this.b.size() - 1 && (view = c0bgs.b) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.rightMargin += DuxUnitExtensionKt.dp2px(8);
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
        }
    }
}

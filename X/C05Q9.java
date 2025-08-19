package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.MusicMaterialCardData;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05Q9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05Q9 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<MusicMaterialCardData> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(parent.getContext(), R.layout.__res_0x7f0d1e3e, parent, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ);
        return new C05QA(viewLIZIZ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        MusicMaterialCardData musicMaterialCardData;
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C05QA) && (musicMaterialCardData = (MusicMaterialCardData) CollectionsKt___CollectionsKt.getOrNull(this.a, i)) != null) {
            C05QA c05qa = (C05QA) holder;
            int itemCount = getItemCount();
            c05qa.getClass();
            int screenWidth = ScreenUtils.INSTANCE.getScreenWidth(c05qa.itemView.getContext());
            if (itemCount <= 1) {
                ViewExtensionFunctionsKt.updateLayoutSize(screenWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, c05qa.itemView);
            } else {
                ViewExtensionFunctionsKt.updateLayoutSize(screenWidth - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, c05qa.itemView);
            }
            SmartImageView smartImageView = c05qa.a;
            if (smartImageView != null) {
                Integer numLJII = musicMaterialCardData.LJII();
                if (numLJII != null && numLJII.intValue() == 9) {
                    dimensionPixelSize = c05qa.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ae3);
                } else {
                    dimensionPixelSize = c05qa.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ae4);
                }
                ViewExtensionFunctionsKt.updateLayoutSize(dimensionPixelSize, dimensionPixelSize, smartImageView);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(musicMaterialCardData.LJIIIIZZ()));
                lightenImageRequestBuilderLoad.LJIILIIL = dimensionPixelSize;
                lightenImageRequestBuilderLoad.LJIILJJIL = dimensionPixelSize;
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(musicMaterialCardData.LIZJ());
            }
            DmtTextView dmtTextView = c05qa.b;
            if (dmtTextView != null) {
                dmtTextView.setText(musicMaterialCardData.LJI());
            }
            DmtTextView dmtTextView2 = c05qa.c;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(musicMaterialCardData.LJFF());
            }
            DuxTextView duxTextView = c05qa.d;
            if (duxTextView != null) {
                duxTextView.setText(musicMaterialCardData.LIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(musicMaterialCardData, 3233));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c05qa.itemView, new ACListenerS40S0100000_2(musicMaterialCardData, 3234));
        }
    }
}

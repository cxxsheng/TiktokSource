package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1421305aa extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1055690dTA a;
    public final List<ImageModel> b;
    public InterfaceC1421205aZ c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1421305aa(C1055690dTA cmtInputContext) {
        Intrinsics.checkNotNullParameter(cmtInputContext, "cmtInputContext");
        this.a = cmtInputContext;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d044b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1421405ab(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1421405ab c1421405ab = (C1421405ab) holder;
        ImageModel imageModel = (ImageModel) ((ArrayList) this.b).get(i);
        c1421405ab.getClass();
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        List<String> urlList = imageModel.getUrlList();
        if (urlList != null && !urlList.isEmpty()) {
            c1421405ab.a.setImageURI(urlList.get(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1421405ab.a, new ACListenerS16S0200000_2(c1421405ab.c, imageModel, 375));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1421405ab.b, new ACListenerS16S0200000_2(c1421405ab, imageModel, 376));
            DuxImageView duxImageView = c1421405ab.b;
            duxImageView.setImageResource(R.drawable.__res_0x7f082ecd);
            duxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            DrawableCompat.setTint(duxImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView.getContext(), R.color.ConstTextInverse));
            ViewExtensionFunctionsKt.setMargin(duxImageView, C1214150hak.LIZIZ(duxImageView), DuxUnitExtensionKt.dp2px(4), DuxUnitExtensionKt.dp2px(4), C1214150hak.LIZ(duxImageView));
            duxImageView.setPadding(DuxUnitExtensionKt.dp2px(2), DuxUnitExtensionKt.dp2px(2), DuxUnitExtensionKt.dp2px(2), DuxUnitExtensionKt.dp2px(2));
            duxImageView.setBackgroundResource(R.drawable.__res_0x7f0807f4);
        }
    }
}

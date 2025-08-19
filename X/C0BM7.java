package X;

import Y.ACListenerS4S0201000_6;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0BM7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BM7 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final int b;
    public final double c;
    public final boolean d;
    public final ArrayList<MediaModel> e;
    public List<Integer> f;
    public List<Integer> g;
    public List<String> h;
    public final int i;
    public boolean j;
    public Function2<? super View, ? super String, Unit> k;
    public Function1<? super List<String>, Unit> l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    public final void LLLLL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            int i = layoutParams.width;
            int i2 = this.i;
            if (i != i2) {
                int i3 = layoutParams.height;
                double d = this.c;
                if (i3 != ((int) (i2 * d))) {
                    layoutParams.width = i2;
                    layoutParams.height = (int) (i2 * d);
                }
            }
        }
    }

    public final void LLLLIL(Collection<? extends MediaModel> mediaTotal) {
        Intrinsics.checkNotNullParameter(mediaTotal, "mediaTotal");
        int size = this.e.size();
        this.e.addAll(mediaTotal);
        int size2 = this.e.size();
        for (int i = 0; i < size2; i++) {
            List<Integer> list = this.f;
            if (list != null) {
                ((ArrayList) list).add(-1);
            }
        }
        notifyItemRangeInserted(size - 1, mediaTotal.size());
    }

    public final void LLLLLIL(Collection<? extends MediaModel> mediaTotal) {
        Intrinsics.checkNotNullParameter(mediaTotal, "mediaTotal");
        this.e.clear();
        this.e.addAll(mediaTotal);
        int size = this.e.size();
        List<Integer> list = this.g;
        if (list == null) {
            this.g = new ArrayList();
        } else {
            ((ArrayList) list).clear();
        }
        List<Integer> list2 = this.f;
        if (list2 == null) {
            this.f = new ArrayList();
        } else {
            ((ArrayList) list2).clear();
        }
        for (int i = 0; i < size; i++) {
            List<Integer> list3 = this.f;
            if (list3 != null) {
                ((ArrayList) list3).add(-1);
            }
        }
        notifyDataSetChanged();
    }

    public final void LLLLJI(int i, C0BM5 c0bm5) {
        int size;
        float f;
        float f2 = 1.0f;
        if (i >= 0) {
            TextView textView = c0bm5.b;
            if (textView != null) {
                textView.setText(String.valueOf(i + 1));
            }
            TextView textView2 = c0bm5.b;
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.__res_0x7f0841ea);
            }
            View view = c0bm5.d;
            if (view != null) {
                view.setVisibility(0);
            }
            f = 1.1f;
        } else {
            TextView textView3 = c0bm5.b;
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = c0bm5.b;
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.__res_0x7f0841e9);
            }
            View view2 = c0bm5.d;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            List<Integer> list = this.g;
            if (list != null) {
                size = ((ArrayList) list).size();
            } else {
                size = 0;
            }
            if (size >= this.b) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            f = 1.0f;
        }
        RemoteImageView remoteImageView = c0bm5.a;
        if (remoteImageView != null) {
            if (remoteImageView.getAlpha() != f2) {
                remoteImageView.setAlpha(f2);
            }
            if (remoteImageView.getScaleX() != f) {
                remoteImageView.setScaleX(f);
                remoteImageView.setScaleY(f);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d0ac3, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C0BM5 c0bm5 = new C0BM5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c0bm5.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qo2);
        c0bm5.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lhq);
        c0bm5.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i0m);
        c0bm5.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tj__res_0x7f0a80b7);
        return c0bm5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0BM5 c0bm5 = (C0BM5) holder;
        LLLLL(c0bm5.a);
        LLLLL(c0bm5.d);
        MediaModel mediaModel = this.e.get(i);
        Intrinsics.checkNotNullExpressionValue(mediaModel, "get(...)");
        MediaModel mediaModel2 = mediaModel;
        List<Integer> list = this.f;
        Intrinsics.checkNotNull(list);
        int iIntValue = ((Number) ((ArrayList) list).get(i)).intValue();
        LLLLJI(iIntValue, c0bm5);
        String fileLocalUriPath = mediaModel2.getFileLocalUriPath();
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        if (!((IExternalService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class))).abilityService().infoService().enableAdapterAndroidR()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            ServiceManager serviceManager2 = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
            sb.append(((IExternalService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(IExternalService.class))).abilityService().infoService().getMediaFileAbsolutePath(mediaModel2));
            fileLocalUriPath = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FileAndroidR url path:");
        sb2.append(fileLocalUriPath);
        sb2.append(", enable Android R:");
        ServiceManager serviceManager3 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager3, "get(...)");
        sb2.append(((IExternalService) ServiceManagerExt.getOrDowngrade(serviceManager3, Reflection.getOrCreateKotlinClass(IExternalService.class))).abilityService().infoService().enableAdapterAndroidR());
        ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb2));
        if (!TextUtils.equals(c0bm5.e, fileLocalUriPath)) {
            c0bm5.e = fileLocalUriPath;
            RemoteImageView remoteImageView = c0bm5.a;
            int i2 = this.i;
            FrescoHelper.LJIILIIL(remoteImageView, fileLocalUriPath, i2, i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bm5.itemView, new ACListenerS4S0201000_6(iIntValue, this, c0bm5, 5));
        FrameLayout frameLayout = c0bm5.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS7S0300000_6(this, c0bm5, mediaModel2, 29));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.contains(C0BM6.LIZ)) {
            List<Integer> list = this.f;
            if (list != null) {
                LLLLJI(((Number) ((ArrayList) list).get(i)).intValue(), (C0BM5) holder);
            } else {
                return;
            }
        }
        super.onBindViewHolder(holder, i, payloads);
    }

    public C0BM7(Context mContext, int i, int i2, boolean z) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = i2;
        this.c = 1.0d;
        this.d = z;
        this.e = new ArrayList<>();
        mContext.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070766);
        this.i = (UIUtils.getScreenWidth(mContext) - ((i - 1) * ((int) UIUtils.dip2Px(mContext, 1.5f)))) / i;
    }
}

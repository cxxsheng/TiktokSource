package X;

import Y.ACListenerS8S0301000_24;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.mob.ECSearchImageEntranceMobEvent;
import com.ss.ugc.aweme.BtnIconInfo;
import com.ss.ugc.aweme.BtnTextInfo;
import com.ss.ugc.aweme.BtnUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078500e3x extends RecyclerView.Adapter<C1078510e3y> {
    public final String a;
    public final Function2<Integer, BtnUnit, Unit> b;
    public final List<BtnUnit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<BtnUnit> list) {
        ((ArrayList) this.c).clear();
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.c).addAll(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1078500e3x(String str, Function2<? super Integer, ? super BtnUnit, Unit> mobClick) {
        Intrinsics.checkNotNullParameter(mobClick, "mobClick");
        this.a = str;
        this.b = mobClick;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0e3e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1078510e3y(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BtnIconInfo btnIconInfo;
        UrlModel urlModel;
        List<String> urlList;
        RoundingParams roundingParams;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        BtnTextInfo btnTextInfo;
        String str;
        TextView textView;
        C1078510e3y holder = (C1078510e3y) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        BtnUnit btnUnit = (BtnUnit) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        holder.getClass();
        if (btnUnit != null && (btnTextInfo = btnUnit.content) != null && (str = btnTextInfo.content) != null && (textView = holder.c) != null) {
            textView.setText(str);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (btnUnit != null && (btnIconInfo = btnUnit.icon) != null && (urlModel = btnIconInfo.iconUrl) != null && (urlList = urlModel.getUrlList()) != null && urlList.size() > 0) {
            try {
                objectRef.element = String.valueOf(CollectionsKt___CollectionsKt.getOrNull(urlList, 0));
                SmartImageView smartImageView = holder.d;
                if (smartImageView == null || (hierarchy2 = smartImageView.getHierarchy()) == null || (roundingParams = hierarchy2.getRoundingParams()) == null) {
                    roundingParams = new RoundingParams();
                }
                float fApplyDimension = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                roundingParams.setCornersRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
                SmartImageView smartImageView2 = holder.d;
                if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
                    hierarchy.setRoundingParams(roundingParams);
                }
                float f = 24;
                FrescoHelper.LJIIIZ(holder.d, (String) objectRef.element, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vi.VideoImageSearchViewHolder", "bi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        View view = holder.e;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS8S0301000_24(holder, (C1078510e3y) i, (int) btnUnit, (BtnUnit) objectRef, (Ref.ObjectRef<String>) 2));
        }
        ECSearchImageEntranceMobEvent eCSearchImageEntranceMobEvent = new ECSearchImageEntranceMobEvent("image_search_entrance_show");
        eCSearchImageEntranceMobEvent.LJJI("search_entrance", "ecom_photo_search_video_watching");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c25828.d79704_i");
        sb.append(i);
        eCSearchImageEntranceMobEvent.LJJII(holder.e, StringBuilderCache.release(sb));
        eCSearchImageEntranceMobEvent.LJJIJIIJI("ecom_photo_search_feed");
        eCSearchImageEntranceMobEvent.LJJLIIJ(Integer.valueOf(i));
        eCSearchImageEntranceMobEvent.LJJLL(holder.a);
        eCSearchImageEntranceMobEvent.LJJI("search_image_url", (String) objectRef.element);
        eCSearchImageEntranceMobEvent.post();
    }
}

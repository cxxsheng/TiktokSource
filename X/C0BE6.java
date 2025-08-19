package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.SpeedRecommendPoiItemView;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0BE6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BE6 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C16XU> a;
    public C0B9U b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public HashMap<String, String> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C16XU> list = this.a;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<C16XU> list = this.a;
        if (list != null && i == list.size()) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new C0B9V(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2946, viewGroup, false));
        }
        return new C0B9W(this, (SpeedRecommendPoiItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2945, viewGroup, false), this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        String code;
        String str;
        int itemViewType = getItemViewType(i);
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                C0B9V c0b9v = (C0B9V) viewHolder;
                if (c0b9v.d.e) {
                    ViewGroup.LayoutParams layoutParams = c0b9v.itemView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) UIUtils.dip2Px(36.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0b9v.itemView, layoutParams);
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(12.0f);
                    c0b9v.itemView.setPadding(iDip2Px, 0, iDip2Px, 0);
                    c0b9v.itemView.setBackgroundResource(R.drawable.__res_0x7f084cd0);
                    c0b9v.b.setImageResource(R.drawable.__res_0x7f084d6c);
                    TextView textView = c0b9v.c;
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0616ee));
                    c0b9v.c.setTextSize(15.0f);
                }
                c0b9v.c.setText(R.string.__res_0x7f11689b);
                c0b9v.c.setContentDescription(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11689c));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0b9v.a, new ACListenerS43S0100000_6(c0b9v, 545));
                return;
            }
            return;
        }
        C16XU c16xu = this.a.get(i);
        C0B9W c0b9w = (C0B9W) viewHolder;
        SpeedRecommendPoiItemView speedRecommendPoiItemView = c0b9w.a;
        boolean z = c0b9w.b;
        boolean z2 = c0b9w.c.e;
        speedRecommendPoiItemView.getClass();
        PoiStruct poiStruct = c16xu.LIZ;
        if (poiStruct != null) {
            speedRecommendPoiItemView.a.setText(poiStruct.getPoiName());
            if (poiStruct.getWithRecommendTag() == 1 && !z) {
                speedRecommendPoiItemView.b.setVisibility(0);
                speedRecommendPoiItemView.b.setText(R.string.__res_0x7f116a93);
            } else {
                speedRecommendPoiItemView.b.setVisibility(8);
            }
        }
        if (z2) {
            ViewGroup.LayoutParams layoutParams2 = speedRecommendPoiItemView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = (int) UIUtils.dip2Px(36.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(speedRecommendPoiItemView, layoutParams2);
            }
            int iDip2Px2 = (int) UIUtils.dip2Px(12.0f);
            speedRecommendPoiItemView.setPadding(iDip2Px2, 0, iDip2Px2, 0);
            speedRecommendPoiItemView.setBackgroundResource(R.drawable.__res_0x7f084cd0);
            speedRecommendPoiItemView.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(speedRecommendPoiItemView.getContext(), R.color.__res_0x7f0616ee));
            speedRecommendPoiItemView.a.setTextSize(15.0f);
            speedRecommendPoiItemView.a.setMaxWidth((int) UIUtils.dip2Px(135.0f));
            speedRecommendPoiItemView.b.setMaxWidth((int) UIUtils.dip2Px(135.0f));
        } else {
            boolean z3 = c16xu.LIZIZ;
            speedRecommendPoiItemView.setSelected(z3);
            if (z3) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(speedRecommendPoiItemView.a.getContext().getResources(), R.color.__res_0x7f0600fd);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(speedRecommendPoiItemView.a.getContext().getResources(), R.color.__res_0x7f060198);
            }
            speedRecommendPoiItemView.a.setSelected(z3);
            speedRecommendPoiItemView.a.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            speedRecommendPoiItemView.b.setSelected(z3);
            speedRecommendPoiItemView.b.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            speedRecommendPoiItemView.a.setMaxWidth((int) UIUtils.dip2Px(110.0f));
            speedRecommendPoiItemView.b.setMaxWidth((int) UIUtils.dip2Px(110.0f));
        }
        SpeedRecommendPoiItemView speedRecommendPoiItemView2 = c0b9w.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) c0b9w.a.a.getText());
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11689a));
        speedRecommendPoiItemView2.setContentDescription(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0b9w.a, new ACListenerS19S0200000_6(c16xu, c0b9w, 120));
        View view = viewHolder.itemView;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("poi_publish_extension_sug_");
        sb2.append(i);
        view.setTag(StringBuilderCache.release(sb2));
        PoiStruct poiStruct2 = c16xu.LIZ;
        if (poiStruct2 == null || c16xu.LJFF) {
            return;
        }
        c16xu.LJFF = true;
        PoiBackendType poiBackendType = poiStruct2.poiBackendType;
        if (poiBackendType != null) {
            code = poiBackendType.getCode();
        } else {
            code = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("poi_id", c16xu.LIZ.poiId);
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", code);
        if (C160M.LIZIZ(c16xu.LIZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
        eventMapBuilderNewBuilder.appendParam("rank_index", String.valueOf(i + 1));
        eventMapBuilderNewBuilder.appendParam("creation_id", this.d);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.f);
        C1002310c54.LIZJ("show_poi_recommend", eventMapBuilderNewBuilder.builder());
    }

    public C0BE6(String str, boolean z, boolean z2, List list) {
        this.a = list;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}

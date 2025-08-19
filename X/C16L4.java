package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16L4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16L4 extends BaseAdapter<MicroAppInfo> {
    public final Context x;
    public final ExtraParams y;

    public final Map<String, String> LLLLZIL(int i) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", ((MicroAppInfo) this.mItems.get(i)).getAppId());
        if (((MicroAppInfo) this.mItems.get(i)).isApp()) {
            str = "micro_app";
        } else {
            str = "micro_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
        eventMapBuilderNewBuilder.appendParam("entrance_form", this.y.getEntranceFrom());
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.y.getEnterFromMerge());
        eventMapBuilderNewBuilder.appendParam("enter_position", this.y.getEnterPosition());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public C16L4(FragmentActivity fragmentActivity, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.x = fragmentActivity;
        this.y = extraParams;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d1e27, viewGroup, false);
        ProfileDarkBgExp.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return new C16L6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        List<T> list;
        C16L6 c16l6;
        String icon;
        if (i >= 0 && (list = this.mItems) != 0 && i < list.size()) {
            String name = null;
            if ((viewHolder instanceof C16L6) && (c16l6 = (C16L6) viewHolder) != null) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", LLLLZIL(i), "com.ss.android.ugc.aweme.favorites.adapter.CollectMicroAppsAdapter", "com.ss.android.ugc.aweme.favorites.adapter.CollectMicroAppsAdapter", "onBindBasicViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "0");
                RemoteImageView remoteImageView = c16l6.a;
                if (remoteImageView != null) {
                    MicroAppInfo microAppInfo = (MicroAppInfo) this.mItems.get(i);
                    if (microAppInfo != null) {
                        icon = microAppInfo.getIcon();
                    } else {
                        icon = null;
                    }
                    remoteImageView.setImageURI(icon);
                }
                DmtTextView dmtTextView = c16l6.b;
                if (dmtTextView != null) {
                    MicroAppInfo microAppInfo2 = (MicroAppInfo) this.mItems.get(i);
                    if (microAppInfo2 != null) {
                        name = microAppInfo2.getName();
                    }
                    dmtTextView.setText(name);
                    dmtTextView.setTypeface(dmtTextView.getTypeface(), 1);
                }
                IMiniAppService service = MiniAppServiceProxy.inst().getService();
                if (service != null) {
                    service.preloadMiniApp(((MicroAppInfo) this.mItems.get(i)).getAppId(), ((MicroAppInfo) this.mItems.get(i)).getType());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16l6.itemView, new DebounceOnClickListener() { // from class: X.16L5
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        List<T> list2;
                        String schema;
                        int i2 = i;
                        if (i2 >= 0 && (list2 = this.mItems) != 0 && i2 < list2.size()) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", this.LLLLZIL(i), "com.ss.android.ugc.aweme.favorites.adapter.CollectMicroAppsAdapter", "com.ss.android.ugc.aweme.favorites.adapter.CollectMicroAppsAdapter$onBindBasicViewHolder$1$2", "doClick", "(Landroid/view/View;)V", "0");
                            MicroAppInfo microAppInfo3 = (MicroAppInfo) this.mItems.get(i);
                            SchemaInfo.Builder builder = new SchemaInfo.Builder(((MicroAppInfo) this.mItems.get(i)).getSchema());
                            String entranceFrom = this.y.getEntranceFrom();
                            Intrinsics.checkNotNullExpressionValue(entranceFrom, "getEntranceFrom(...)");
                            builder.bdpLogField("entrance_form", entranceFrom);
                            String enterFromMerge = this.y.getEnterFromMerge();
                            Intrinsics.checkNotNullExpressionValue(enterFromMerge, "getEnterFromMerge(...)");
                            builder.bdpLogField("enter_from_merge", enterFromMerge);
                            String enterPosition = this.y.getEnterPosition();
                            Intrinsics.checkNotNullExpressionValue(enterPosition, "getEnterPosition(...)");
                            builder.bdpLogField("enter_position", enterPosition);
                            SchemaInfo schemaInfoBuild = builder.build();
                            if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
                                schema = ((MicroAppInfo) this.mItems.get(i)).getSchema();
                            }
                            microAppInfo3.setSchema(schema);
                            IMiniAppService service2 = MiniAppServiceProxy.inst().getService();
                            if (service2 != null) {
                                C16L4 c16l4 = this;
                                service2.openMiniApp(c16l4.x, (MicroAppInfo) c16l4.mItems.get(i), this.y);
                            }
                        }
                    }
                });
            }
        }
    }
}

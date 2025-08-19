package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.challenge.lynx.DefaultBulletContainer;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333250kgq extends DefaultBulletContainer implements Observer<C09BC> {
    public final ChallengeDetailParam n;

    @Override // X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.challenge.lynx.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.challenge.lynx.DefaultBulletContainer
    public final JSONObject LJJIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("keyword", "");
        jSONObject.put("logPb", GsonUtil.fromJson(GsonUtil.toJson(this.j), Map.class));
        jSONObject.put("preIndex", -1);
        jSONObject.put("scrollIndex", -1);
        jSONObject.put("tag_id", this.n.getCid());
        jSONObject.put("previous_page", this.n.getEnterFrom());
        jSONObject.put("rank", this.d);
        jSONObject.put("reactId", this.c);
        jSONObject.put("screenWidth", UIUtils.getScreenWidth(this.e));
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.challenge.lynx.DefaultBulletContainer
    public final void LJJIJIIJI(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        InterfaceC1333260kgr interfaceC1333260kgrLJFF = ISearchService.Companion.LIZ(ISearchService.LIZ).LJFF();
        Intrinsics.checkNotNull(interfaceC1333260kgrLJFF);
        interfaceC1333260kgrLJFF.LIZ("fail");
    }

    public final void LJJIJL(DynamicPatch dynamicPatch) {
        ISearchService.Companion companion = ISearchService.LIZ;
        InterfaceC1333260kgr interfaceC1333260kgrLJFF = ISearchService.Companion.LIZ(companion).LJFF();
        Intrinsics.checkNotNull(interfaceC1333260kgrLJFF);
        ISearchService.Companion.LIZ(companion).LJ(dynamicPatch);
        if (dynamicPatch != null) {
            dynamicPatch.getSchema();
        }
        interfaceC1333260kgrLJFF.LIZIZ();
    }

    public final void LJJIJLIJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1333260kgr interfaceC1333260kgrLJFF = ISearchService.Companion.LIZ(ISearchService.LIZ).LJFF();
        Intrinsics.checkNotNull(interfaceC1333260kgrLJFF);
        interfaceC1333260kgrLJFF.LIZ(BgAudioManagerClient.API_CALLBACK_EXCEPTION);
    }

    public final void LJJIL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1333260kgr interfaceC1333260kgrLJFF = ISearchService.Companion.LIZ(ISearchService.LIZ).LJFF();
        Intrinsics.checkNotNull(interfaceC1333260kgrLJFF);
        interfaceC1333260kgrLJFF.LIZ("start");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "mix_feed_fragment_status")) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            if (((Boolean) obj2).booleanValue()) {
                LJJIJIL("viewAppear", new JSONObject());
            } else {
                LJJIJIL("viewDisappear", new JSONObject());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.lynx.DefaultBulletContainer
    public final void LJJIJIIJIL(int i, String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        InterfaceC1333260kgr interfaceC1333260kgrLJFF = ISearchService.Companion.LIZ(ISearchService.LIZ).LJFF();
        Intrinsics.checkNotNull(interfaceC1333260kgrLJFF);
        interfaceC1333260kgrLJFF.LIZ("success");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1333250kgq(RecyclerView recyclerView, C0LYE itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        InterfaceC926470a6k interfaceC926470a6kLIZ = C0BDB.LIZIZ.LIZ(recyclerView);
        if (interfaceC926470a6kLIZ == null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC926470a6kLIZ = C1035790cx4.LIZ(context).a;
        }
        Intrinsics.checkNotNull(interfaceC926470a6kLIZ);
        this.n = interfaceC926470a6kLIZ.Tc();
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1072290dtw implements InterfaceC1067450dm8 {
    public final Aweme a;
    public final SlidesDetailParams b;
    public final String c;

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return this.b.getReferrerTrackNode();
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZIZ(params);
        Aweme aweme = this.a;
        if (aweme == null) {
            return;
        }
        LIZ(params, aweme);
    }

    public void LIZIZ(C03B7 params) {
        JSONObject extraInfoJson;
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(ProfileManager.VERSION, "is_graphic_minidetail", false, "default");
        params.LIZJ(this.c, "enter_from", false, "default");
        params.LIZJ("graphic_minidetail", "from_page", false, "default");
        params.LIZJ("2", "flow_type", false, "default");
        params.LIZJ(C2VariableStore.INSTANCE.getProcessId(this.c), "process_id", false, "default");
        CommonUtilsKt.LJIL(params, "search_params", this.b.getSearchParams());
        C1068800doJ.LIZJ(params, "pre_enter_method", C564550LyM.LIZIZ(this.b), "default");
        C1068800doJ.LIZJ(params, "hashtag_from_group_id", this.b.getHashTagFromGroupId(), "default");
        params.LIZJ(this.b.getPreviousPage(), "previous_page", false, "default");
        Aweme aweme = this.a;
        if (aweme != null && (extraInfoJson = aweme.getExtraInfoJson()) != null && (strOptString = extraInfoJson.optString("search_dual_params")) != null && strOptString.length() > 0 && strOptString != null) {
            params.LIZJ(strOptString, "search_dual_params", false, "default");
        }
    }

    public AbstractC1072290dtw(C1068860doP pageData, Aweme aweme) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.a = aweme;
        SlidesDetailParams slidesDetailParams = pageData.LIZ;
        this.b = slidesDetailParams;
        String eventType = slidesDetailParams.getEventType();
        this.c = eventType == null ? "" : eventType;
    }

    public void LIZ(C03B7 params, Aweme aweme) {
        int size;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(Integer.valueOf(aweme.getAwemeType()), "aweme_type", false, "default");
        params.LIZJ(Integer.valueOf(aweme.mediaType), "media_type", false, "default");
        params.LIZJ(aweme.getAid(), "group_id", false, "default");
        params.LIZJ(aweme.getAuthorUid(), "author_id", false, "default");
        CommonUtilsKt.LJIL(params, "log_pb", C14KB.LIZJ(aweme, Integer.valueOf(this.b.getPageType())));
        List<ImageUrlStruct> list = aweme.images;
        int length = 0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        params.LIZJ(Integer.valueOf(size), "pic_cnt", false, "default");
        String desc = aweme.getDesc();
        if (desc != null) {
            length = desc.length();
        }
        params.LIZJ(Integer.valueOf(length), "text_length", false, "default");
        params.LIZJ(Integer.valueOf(AwemeUtilKt.isFromNotes(aweme) ? 1 : 0), "is_note", false, "default");
        params.LIZJ(Integer.valueOf(C1660490tCe.LJIIJJI(aweme) ? 1 : 0), "is_slides", false, "default");
        params.LIZJ(Integer.valueOf(aweme.isLivePhoto), "is_live_photo", false, "default");
        params.LIZJ(Integer.valueOf(aweme.isNewTextMode), "is_have_new_text", false, "default");
    }
}

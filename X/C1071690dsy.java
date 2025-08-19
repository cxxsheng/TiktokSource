package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.track.PhotosCardTrackNode$fillCardParams$1;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071690dsy extends AbstractC1072290dtw {
    public final C1072310dty d;
    public final Reference<Context> e;
    public final C1071630dss f;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return this.f;
    }

    @Override // X.AbstractC1072290dtw
    public final void LIZIZ(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        params.LIZJ(this.b.getEnterMethod(), "related_entrance_type", false, "default");
    }

    @Override // X.AbstractC1072290dtw
    public final void LIZ(C03B7 params, Aweme aweme) {
        boolean z;
        Context context;
        Object obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZ(params, aweme);
        params.LIZJ(Integer.valueOf(this.d.LJFF), "item_rank", false, "default");
        boolean z2 = true;
        if (StringExtKt.isNotNullOrEmpty(aweme.getAid()) && Intrinsics.areEqual(aweme.getAid(), this.b.getAwemeId())) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        String str = this.c;
        if (!C16EO.LJJJI(str) && !TextUtils.equals("homepage_square", str)) {
            z2 = false;
        }
        String str2 = ProfileManager.VERSION;
        if (z2) {
            if (z3) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            params.LIZJ(obj, "is_outer", false, "default");
            Boolean bool = (Boolean) aweme.getOtherParam("IS_FROM_PREVIEW_DIRECT_CLICK_AND_IN_OUTER");
            if (bool != null && bool.booleanValue()) {
                params.LIZJ(ProfileManager.VERSION, "dual_is_direct_click", false, "default");
                aweme.putOtherParams("IS_FROM_PREVIEW_DIRECT_CLICK_AND_IN_OUTER", Boolean.FALSE);
            }
        }
        if (!z3) {
            str2 = "0";
        }
        params.LIZJ(str2, "is_related_sug", false, "default");
        if (z3) {
            params.LIZJ(this.b.getAwemeId(), "from_detail_gid", false, "default");
            params.LIZJ(this.b.getAwemeId(), "from_gid", false, "default");
        }
        C21588319Ty c21588319Ty = C21588319Ty.LIZIZ;
        Reference<Context> reference = this.e;
        if (reference != null) {
            context = reference.get();
        } else {
            context = null;
        }
        c21588319Ty.LJFF(aweme, context, new PhotosCardTrackNode$fillCardParams$1(params));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071690dsy(C1068860doP pageData, C1072310dty cardData, Reference<Context> reference) {
        super(pageData, cardData.LIZ);
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.d = cardData;
        this.e = reference;
        this.f = new C1071630dss(pageData, cardData);
    }
}

package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0zwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919350zwA {

    @SerializedName("name")
    public String LIZ = "购物消息";

    @SerializedName("image_url")
    public UrlModel LIZIZ;

    @SerializedName("jump_schema")
    public String LIZJ;

    @SerializedName("jump_schema_search")
    public String LIZLLL;

    public final UrlModel LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1919350zwA() {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri("tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image");
        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf("https://p3-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image", "https://p6-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image", "https://p9-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image", "https://p26-notice.byteimg.com/tos-cn-i-oz223ldsj9/89d57b48dc90417e938b3cbb9944d000.png~tplv-oz223ldsj9-image.image"));
        Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        urlModel.setWidth(numValueOf);
        urlModel.setHeight(numValueOf);
        this.LIZIZ = urlModel;
        this.LIZJ = "sslocal://ecomcs_im/message_list?origin_enter_from=dm";
        this.LIZLLL = "sslocal://ecomcs_im/message_list?origin_enter_from=dm_search";
    }
}

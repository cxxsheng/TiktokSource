package X;

import com.bytedance.android.live.api.IFlexImageStruct;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;

/* renamed from: X.0A9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262260A9l {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName("rich_text")
    public IText LIZIZ;

    @SerializedName("scheme_url")
    public String LIZJ;

    @SerializedName("duration")
    public int LIZLLL;

    @SerializedName("background_image")
    public IFlexImageStruct LJ;

    @SerializedName("arrow_image")
    public IImageModel LJFF;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int LJI;

    @SerializedName("arrow_position")
    public int LJII;
    public final String LJIIIIZZ;
    public Map<String, String> LJIIIZ;

    public C262260A9l() {
        this.LIZ = "";
        this.LIZIZ = (IText) C21248617yr.LIZLLL(IText.class);
        this.LIZJ = "";
        this.LIZLLL = 3;
        this.LJIIIIZZ = "";
    }

    public final IImageModel LIZ() {
        if (this.LJ != null) {
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            iImageModel.setUri(this.LJ.getUri());
            iImageModel.setUrls(this.LJ.getUrlList());
            return iImageModel;
        }
        return null;
    }

    public C262260A9l(IText iText, String str, int i, String str2) {
        this.LIZ = "";
        C21248617yr.LIZLLL(IText.class);
        this.LJIIIIZZ = "";
        this.LIZIZ = iText;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJIIIIZZ = str2;
    }
}

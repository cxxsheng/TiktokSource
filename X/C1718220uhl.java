package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1718220uhl extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LJIIJ;

    @Override // X.AbstractC1722200uoB
    public boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_ic_solid_heart;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1718440ui7
    public final boolean isEnable() {
        return this.LIZ.LJI;
    }

    @Override // X.AbstractC1718440ui7
    public final UrlModel LJIIJJI() {
        String strLIZ;
        EmojiConfig emojiConfigLJFF = IMResourceManager.LJFF();
        if (emojiConfigLJFF != null && (strLIZ = emojiConfigLJFF.LIZ()) != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(strLIZ);
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZ));
            return urlModel;
        }
        return null;
    }

    @Override // X.AbstractC1718440ui7
    public final boolean LJIIL() {
        String strLIZ;
        EmojiConfig emojiConfigLJFF = IMResourceManager.LJFF();
        if (emojiConfigLJFF != null) {
            strLIZ = emojiConfigLJFF.LIZ();
        } else {
            strLIZ = null;
        }
        return !TextUtils.isEmpty(strLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718220uhl(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 8;
    }
}

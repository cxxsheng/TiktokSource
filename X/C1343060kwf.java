package X;

import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343060kwf {
    public static final C1343060kwf LIZ = new C1343060kwf();

    public static void LIZ(FragmentActivity context, SimpleDraweeView portraitCover, AiPortraitModelStruct aiPortraitModelStruct) {
        String str;
        List<String> urlListImpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(portraitCover, "portraitCover");
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        genericDraweeHierarchyBuilder.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0804d5));
        genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.asCircle());
        portraitCover.setHierarchy(genericDraweeHierarchyBuilder.build());
        if (aiPortraitModelStruct != null) {
            if (aiPortraitModelStruct.getTaskStatusImpl() == 2) {
                UrlStruct coverImpl = aiPortraitModelStruct.getCoverImpl();
                if (coverImpl == null || (urlListImpl = coverImpl.getUrlListImpl()) == null || (str = urlListImpl.get(0)) == null) {
                    str = "";
                }
                FrescoHelper.bindImage(portraitCover, str);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("res://");
            sb.append(portraitCover.getContext().getPackageName());
            sb.append('/');
            sb.append(C535370KsO.LIZ(Integer.valueOf(aiPortraitModelStruct.getModelUserTypeImpl())));
            portraitCover.setImageURI(Uri.parse(StringBuilderCache.release(sb)));
            return;
        }
        portraitCover.setImageResource(R.drawable.__res_0x7f080369);
    }
}

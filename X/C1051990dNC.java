package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051990dNC {
    public static void LIZ(View view, Comment comment, int i, ImageView imageView, BravoCommengLongPanelConfig bravoCommengLongPanelConfig) {
        FragmentActivity fragmentActivity;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        List<CommentImageStruct> imageList2;
        CommentImageStruct commentImageStruct2;
        UrlModel mediumUrl;
        ImageView imageView2 = imageView;
        Intrinsics.checkNotNullParameter(view, "view");
        if (comment == null) {
            return;
        }
        Context context = view.getContext();
        List listFilterNotNull = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            List<CommentImageStruct> imageList3 = comment.getImageList();
            if (imageList3 != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList3, i)) != null && (originUrl = commentImageStruct.getOriginUrl()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(originUrl.getUri(), originUrl.getUrlList()));
                lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
                lightenImageRequestBuilderLoad.callerId("comment_feed_image");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.loadBitmap();
                if (C1065530dj2.LIZ() && (imageList2 = comment.getImageList()) != null && (commentImageStruct2 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, i)) != null && (mediumUrl = commentImageStruct2.getMediumUrl()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new C2226908hE(mediumUrl.getUri(), mediumUrl.getUrlList()));
                    lightenImageRequestBuilderLoad2.with(UGFileUtilsKt.getContext());
                    lightenImageRequestBuilderLoad2.loadBitmap();
                }
            }
            List<Comment> listLIZ = C1052860dOb.LIZ(comment, CollectionsKt__CollectionsJVMKt.listOf(comment));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String cid = comment.getCid();
            if (cid != null) {
                linkedHashMap.put(cid, Long.valueOf(System.currentTimeMillis()));
            }
            FpsMonitorFactory.Companion.create("transition_comment_feed").start();
            int i2 = 0;
            if (!C1065530dj2.LIZ() && ((imageList = comment.getImageList()) == null || imageList.size() != 1)) {
                imageView2 = null;
            }
            C1051940dN7 c1051940dN7 = new C1051940dN7();
            if (listLIZ != null) {
                listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZ);
            }
            C1051980dNB c1051980dNB = new C1051980dNB(null, listFilterNotNull, null, null, 12);
            if (listLIZ != null) {
                Iterator<Comment> it = listLIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next(), comment)) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
            }
            c1051940dN7.LJI(c1051980dNB, new C1051950dN8(null, i2, i, null, false, true, false, false, false, null, true, bravoCommengLongPanelConfig, false, 22480));
            c1051940dN7.LIZJ(new C1051970dNA(fragmentActivity, null, Boolean.FALSE, null, null, imageView2, true, 88));
        }
    }
}

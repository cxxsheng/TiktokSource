package Y;

import X.C1357210lJU;
import X.C1402430mUQ;
import X.C1668330tPI;
import X.C939510aRm;
import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.NowPostInfo;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ACallableS14S0210000_29 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS14S0210000_29 aCallableS14S0210000_29) {
        return ((C1357210lJU) aCallableS14S0210000_29.l0).LIZLLL.LIZIZ((Effect) aCallableS14S0210000_29.l1, aCallableS14S0210000_29.z2).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29((C1357210lJU) aCallableS14S0210000_29.l0, 1196), 27));
    }

    public static final Object call$0(ACallableS14S0210000_29 aCallableS14S0210000_29) {
        String aid;
        NowPostInfo nowPostInfo;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        List<String> urlList;
        String str;
        List<String> urlList2;
        String str2;
        List<String> urlList3;
        String str3;
        List<String> urlList4;
        String str4;
        Map mapEmptyMap;
        String strBackFilePath;
        String strFrontFilePath;
        List<C1402430mUQ> list = (List) aCallableS14S0210000_29.l0;
        Context context = (Context) aCallableS14S0210000_29.l1;
        boolean z = aCallableS14S0210000_29.z2;
        for (C1402430mUQ c1402430mUQ : list) {
            LinkedHashSet<String> linkedHashSet = C1668330tPI.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadMomentModel moment = ");
            Aweme aweme = c1402430mUQ.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C939510aRm.LIZ("MomentPreloadManager", StringBuilderCache.release(sb));
            if (c1402430mUQ.LJII()) {
                if (c1402430mUQ.LJIIIIZZ()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    IMomentPublishModel iMomentPublishModel = c1402430mUQ.LIZJ;
                    String str5 = "";
                    if (iMomentPublishModel == null || (strBackFilePath = IMomentPublishModelKt.backFilePath(iMomentPublishModel)) == null) {
                        strBackFilePath = "";
                    }
                    Uri uriFromFile = Uri.fromFile(new File(strBackFilePath));
                    if (uriFromFile == null) {
                        uriFromFile = Uri.EMPTY;
                    }
                    Intrinsics.checkNotNull(uriFromFile);
                    linkedHashMap.put("background_uri", uriFromFile);
                    IMomentPublishModel iMomentPublishModel2 = c1402430mUQ.LIZJ;
                    if (iMomentPublishModel2 != null && (strFrontFilePath = IMomentPublishModelKt.frontFilePath(iMomentPublishModel2)) != null) {
                        str5 = strFrontFilePath;
                    }
                    Uri uriFromFile2 = Uri.fromFile(new File(str5));
                    if (uriFromFile2 == null) {
                        uriFromFile2 = Uri.EMPTY;
                    }
                    Intrinsics.checkNotNull(uriFromFile2);
                    linkedHashMap.put("drag_uri", uriFromFile2);
                    mapEmptyMap = linkedHashMap;
                } else {
                    Aweme aweme2 = c1402430mUQ.LIZ;
                    if (aweme2 != null && (nowPostInfo = aweme2.nowPostInfo) != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        UrlModel urlModel = nowPostInfo.backImage;
                        if (urlModel == null || (urlList4 = urlModel.getUrlList()) == null || (str4 = urlList4.get(0)) == null || (uri = Uri.parse(str4)) == null) {
                            uri = Uri.EMPTY;
                        }
                        Intrinsics.checkNotNull(uri);
                        linkedHashMap2.put("background_uri", uri);
                        UrlModel urlModel2 = nowPostInfo.backImageThumbnail;
                        if (urlModel2 == null || (urlList3 = urlModel2.getUrlList()) == null || (str3 = urlList3.get(0)) == null || (uri2 = Uri.parse(str3)) == null) {
                            uri2 = Uri.EMPTY;
                        }
                        Intrinsics.checkNotNull(uri2);
                        linkedHashMap2.put("background_thumbnail_uri", uri2);
                        UrlModel urlModel3 = nowPostInfo.frontImage;
                        if (urlModel3 == null || (urlList2 = urlModel3.getUrlList()) == null || (str2 = urlList2.get(0)) == null || (uri3 = Uri.parse(str2)) == null) {
                            uri3 = Uri.EMPTY;
                        }
                        Intrinsics.checkNotNull(uri3);
                        linkedHashMap2.put("drag_uri", uri3);
                        UrlModel urlModel4 = nowPostInfo.frontImageThumbnail;
                        if (urlModel4 == null || (urlList = urlModel4.getUrlList()) == null || (str = urlList.get(0)) == null || (uri4 = Uri.parse(str)) == null) {
                            uri4 = Uri.EMPTY;
                        }
                        Intrinsics.checkNotNull(uri4);
                        linkedHashMap2.put("drag_thumbnail_uri", uri4);
                        mapEmptyMap = linkedHashMap2;
                    } else {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                }
                Uri uri5 = (Uri) mapEmptyMap.get("background_thumbnail_uri");
                if (uri5 == null) {
                    uri5 = Uri.EMPTY;
                }
                Uri uri6 = (Uri) mapEmptyMap.get("drag_thumbnail_uri");
                if (uri6 == null) {
                    uri6 = Uri.EMPTY;
                }
                Uri uri7 = (Uri) mapEmptyMap.get("background_uri");
                if (uri7 == null) {
                    uri7 = Uri.EMPTY;
                }
                Uri uri8 = (Uri) mapEmptyMap.get("drag_uri");
                if (uri8 == null) {
                    uri8 = Uri.EMPTY;
                }
                if (!C1668330tPI.LIZ(context, uri5)) {
                    C1668330tPI.LIZIZ(context, uri5);
                }
                if (!C1668330tPI.LIZ(context, uri6)) {
                    C1668330tPI.LIZIZ(context, uri6);
                }
                if (z) {
                    if (!C1668330tPI.LIZ(context, uri7)) {
                        C1668330tPI.LIZIZ(context, uri7);
                    }
                    if (!C1668330tPI.LIZ(context, uri8)) {
                        C1668330tPI.LIZIZ(context, uri8);
                    }
                }
            } else {
                Uri uriLIZ = c1402430mUQ.LIZ(1);
                Uri uriLIZ2 = c1402430mUQ.LIZ(0);
                if (!C1668330tPI.LIZ(context, uriLIZ)) {
                    C1668330tPI.LIZIZ(context, uriLIZ);
                }
                if (z && !C1668330tPI.LIZ(context, uriLIZ2)) {
                    C1668330tPI.LIZIZ(context, uriLIZ2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS14S0210000_29(Context context, List list, int i) {
        this.$t = i;
        this.l0 = list;
        this.l1 = context;
        this.z2 = true;
    }

    public ACallableS14S0210000_29(C1357210lJU c1357210lJU, Effect effect, boolean z, int i) {
        this.$t = i;
        this.l0 = c1357210lJU;
        this.l1 = effect;
        this.z2 = z;
    }
}

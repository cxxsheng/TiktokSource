package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeTypeSignalSupport;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218351BlG {
    public PageType LIZ;
    public PageType LIZIZ;

    public C2218351BlG() {
        PageType pageType = PageType.UNKNOWN;
        this.LIZ = pageType;
        this.LIZIZ = pageType;
    }

    public final PageType LIZ() {
        if (TranscodeTypeSignalSupport.LIZ()) {
            if (this.LIZ.getNotUnknown()) {
                return this.LIZ;
            }
            return this.LIZIZ;
        }
        if (this.LIZIZ.getNotUnknown()) {
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public static void LIZJ(C2218351BlG c2218351BlG, BulletContext bulletContext) {
        ISchemaData schemaData;
        String str;
        PageType pageType;
        PageType pageType2;
        Map<String, String> queryItems;
        Map<String, String> queryItems2;
        c2218351BlG.getClass();
        String str2 = null;
        if (bulletContext != null && bulletContext.getSchemaData() != null && (schemaData = bulletContext.getSchemaData()) != null && schemaData.getQueryItems() != null) {
            ISchemaData schemaData2 = bulletContext.getSchemaData();
            if (schemaData2 != null && (queryItems2 = schemaData2.getQueryItems()) != null) {
                str = queryItems2.get("web_movie_transcode");
            } else {
                str = null;
            }
            ISchemaData schemaData3 = bulletContext.getSchemaData();
            if (schemaData3 != null && (queryItems = schemaData3.getQueryItems()) != null) {
                str2 = queryItems.get("web_novel_transcode");
            }
            if (TranscodeTypeSignalSupport.LIZ()) {
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    pageType2 = PageType.VIDEO;
                } else if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                    pageType2 = PageType.NOVEL;
                } else {
                    pageType2 = PageType.NORMAL;
                }
                c2218351BlG.LIZ = pageType2;
                return;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                pageType = PageType.VIDEO;
            } else {
                pageType = PageType.NOVEL;
            }
            c2218351BlG.LIZ = pageType;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZIZ(String str, Function1<? super PageType, Unit> function1) {
        if (str == null) {
        }
        PageType pageType = this.LIZIZ;
        PageType pageType2 = PageType.UNKNOWN;
        if (pageType != pageType2) {
            return;
        }
        switch (str.hashCode()) {
            case -1039745817:
                if (str.equals(LiveAudienceAvatarConfig.DEFAULT)) {
                    PageType pageType3 = PageType.NORMAL;
                    this.LIZIZ = pageType3;
                    if (function1 != null) {
                        function1.invoke(pageType3);
                        break;
                    }
                }
                break;
            case -284840886:
                if (str.equals("unknown")) {
                    this.LIZIZ = pageType2;
                    if (function1 != null) {
                        function1.invoke(pageType2);
                        break;
                    }
                }
                break;
            case 105010748:
                if (str.equals("novel")) {
                    PageType pageType4 = PageType.NOVEL;
                    this.LIZIZ = pageType4;
                    if (function1 != null) {
                        function1.invoke(pageType4);
                        break;
                    }
                }
                break;
            case 106069776:
                if (str.equals("other")) {
                    PageType pageType5 = PageType.OTHER;
                    this.LIZIZ = pageType5;
                    if (function1 != null) {
                        function1.invoke(pageType5);
                        break;
                    }
                }
                break;
            case 112202875:
                if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                    PageType pageType6 = PageType.VIDEO;
                    this.LIZIZ = pageType6;
                    if (function1 != null) {
                        function1.invoke(pageType6);
                        break;
                    }
                }
                break;
        }
    }
}

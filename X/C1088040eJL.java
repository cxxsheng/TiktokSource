package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.ab.DouPlusShareAnimModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("dou_plus_share_bar_anim")
/* renamed from: X.0eJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088040eJL {
    public static final UrlModel LIZ;
    public static final UrlModel LIZIZ;

    static {
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf("https://p3.douyinpic.com/aweme-client-static-resource/dou_plus_anim_dark_mode.webp~tplv-obj.image"));
        LIZ = urlModel;
        UrlModel urlModel2 = new UrlModel();
        urlModel2.setUrlList(CollectionsKt__CollectionsKt.arrayListOf("https://p6.douyinpic.com/aweme-client-static-resource/dou_plus_anim_light_mode.webp~tplv-obj.image"));
        LIZIZ = urlModel2;
        new DouPlusShareAnimModel(urlModel, urlModel2);
    }

    @JvmStatic
    public static final UrlModel LIZ() {
        UrlModel darkModeAnimModel;
        try {
            DouPlusShareAnimModel douPlusShareAnimModel = (DouPlusShareAnimModel) SettingsManager.getInstance().getValue("dou_plus_share_bar_anim", DouPlusShareAnimModel.class);
            if (douPlusShareAnimModel == null || (darkModeAnimModel = douPlusShareAnimModel.getDarkModeAnimModel()) == null) {
                return LIZ;
            }
            return darkModeAnimModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ab.dou17", "gdouplu1darani1urmod", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }

    @JvmStatic
    public static final UrlModel LIZIZ() {
        UrlModel lightModeAnimModel;
        try {
            DouPlusShareAnimModel douPlusShareAnimModel = (DouPlusShareAnimModel) SettingsManager.getInstance().getValue("dou_plus_share_bar_anim", DouPlusShareAnimModel.class);
            if (douPlusShareAnimModel == null || (lightModeAnimModel = douPlusShareAnimModel.getLightModeAnimModel()) == null) {
                return LIZIZ;
            }
            return lightModeAnimModel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ab.dou17", "gdouplu1ligani1urmod", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZIZ;
        }
    }
}

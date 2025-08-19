package X;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.goldbooster.api.ActivitySettingsModelTypeAdapter;
import com.ss.android.ugc.aweme.goldbooster.api.PopupActionTypeAdapter;
import com.ss.android.ugc.aweme.goldbooster.api.PopupInfoTypeAdapter;
import com.ss.android.ugc.aweme.goldbooster.api.SingleSettingsModelTypeAdapter;
import com.ss.android.ugc.aweme.goldbooster.api.WidgetWrapperTypeAdapter;
import com.ss.android.ugc.aweme.goldbooster_api.model.ActivitySettingsModel;
import com.ss.android.ugc.aweme.goldbooster_api.model.SingleSettingModel;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper;

/* renamed from: X.0fnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145170fnU {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(C1143210fkK.class, new PopupInfoTypeAdapter());
        gsonBuilder.registerTypeAdapter(ActivitySettingsModel.class, new ActivitySettingsModelTypeAdapter());
        gsonBuilder.registerTypeAdapter(SingleSettingModel.class, new SingleSettingsModelTypeAdapter());
        gsonBuilder.registerTypeAdapter(WidgetWrapper.class, new WidgetWrapperTypeAdapter());
        gsonBuilder.registerTypeAdapter(PopupAction.class, new PopupActionTypeAdapter());
        LIZ = gsonBuilder.create();
    }
}

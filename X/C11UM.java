package X;

import com.ss.android.ad.applinksdk.model.BizLineType;
import org.json.JSONObject;

/* renamed from: X.11UM, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C11UM {
    boolean distinctDir();

    boolean enablePause();

    String getAppIcon();

    BizLineType getBizLineType();

    int getCallScene();

    String getComplianceData();

    C11UK getDeepLink();

    JSONObject getDownloadSettings();

    String getDownloadUrl();

    JSONObject getExtra();

    String getFilePath();

    long getId();

    String getLogExtra();

    int getModelType();

    String getName();

    String getPackageName();

    C11UG getQuickAppModel();

    int getVersionCode();

    String getVersionName();

    boolean isAd();

    boolean isNeedWifi();

    boolean isShowToast();

    C11UI setFilePath(String str);
}

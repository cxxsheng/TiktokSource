package X;

import java.util.LinkedList;
import org.json.JSONObject;

/* renamed from: X.11PS, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C11PS {
    C11UK getAdDeepLink();

    String getAppQuickAppUrl();

    boolean getAutoInstall();

    String getCid();

    LinkedList<String> getClickTrackUrlList();

    String getDownloadAppIcon();

    String getDownloadAppName();

    String getDownloadAppPackageName();

    String getDownloadAppVersion();

    String getDownloadToast();

    String getDownloadUrl();

    JSONObject getExtra();

    String getGroupId();

    int getLinkMode();

    String getLogExtra();

    int getModelType();

    String getSourceAvatar();

    boolean isAd();

    boolean isEnableShowComplianceDialog();

    boolean isStarMapLink();
}

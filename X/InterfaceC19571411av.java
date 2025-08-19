package X;

import android.os.Bundle;
import com.ss.android.download.api.model.DeepLink;
import java.util.LinkedList;
import org.json.JSONObject;

/* renamed from: X.11av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19571411av {
    Bundle LIZ();

    String LIZIZ();

    String LIZJ();

    boolean LIZLLL();

    DeepLink getAdDeepLink();

    String getAdType();

    String getAppQuickAppUrl();

    boolean getAutoInstall();

    String getBaseUrl();

    String getCid();

    LinkedList<String> getClickTrackUrlList();

    String getDownloadAppIcon();

    String getDownloadAppName();

    String getDownloadAppPackageName();

    String getDownloadAppVersion();

    int getDownloadMode();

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

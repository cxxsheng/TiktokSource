package X;

import android.app.Activity;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.AppGraphResponse;
import com.bytedance.oscar.channel.NetFilterList;
import java.io.File;
import java.util.List;
import okhttp3.WebSocket;

/* renamed from: X.0XeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC857830XeE {
    void LIZ();

    void LIZIZ();

    WebSocket LIZJ(String str, String str2);

    String LIZLLL();

    String LJ(String str, String str2);

    String LJFF();

    AppGraphResponse LJI(String str);

    void LJII();

    NetFilterList LJIIIIZZ();

    void LJIIIZ(String str, String str2, String str3);

    String LJIIJ();

    void LJIIJJI();

    String LJIIL();

    String LJIILIIL(File file);

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL(Activity activity);

    String LJIIZILJ();

    boolean LJIJ(String str, String str2, String str3);

    void LJIJI(String str);

    String LJIJJ();

    String LJIJJLI();

    void LJIL(String str, String str2);

    String LJJ();

    boolean LJJI(String str);

    String LJJIFFI();

    String LJJII();

    String LJJIII();

    void LJJIIJ();

    String LJJIIJZLJL();

    List<String> LJJIIZ();

    String appId();

    String appName();

    void deleteRecordPermission();

    String getCurrentPage();

    String getCurrentTag();

    AccountInfo getPersonalAccountList(String str);

    AccountInfo getPublicAccountList();

    void getUserAccountName();

    boolean isLogin();

    void logout();

    boolean requestLoginInfo(String str, String str2);

    void restartApp();

    boolean saveAccountInfo(String str, String str2, String str3, String str4, int i);

    String updateVersionCode();

    String versionName();
}

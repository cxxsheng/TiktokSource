package X;

import Y.AObjectS171S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.SurfaceView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment$recognizeSenseMsgCallback$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0vPD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1745160vPD {
    String LIZ();

    void LIZIZ(FragmentActivity fragmentActivity, String str);

    void LIZJ(FragmentActivity fragmentActivity);

    Uri LIZLLL(Context context, String str, String str2, String str3, String str4);

    String LJ();

    void LJFF();

    void LJI(String str, Function1 function1);

    boolean LJII();

    IAVProcessService LJIIIIZZ();

    void LJIIIZ(boolean z, Context context, Function1<Object, Unit> function1, Function0<Unit> function0);

    C1744510vOA LJIIJ(String str, String str2, String str3);

    boolean LJIIJJI(InterfaceC1732810v5I interfaceC1732810v5I, String str);

    String LJIIL();

    boolean LJIILIIL(String str);

    void LJIILJJIL(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, AObjectS171S0100000_34 aObjectS171S0100000_34, AObjectS171S0100000_34 aObjectS171S0100000_342);

    void LJIILL(C21447318po c21447318po, C21446518pg c21446518pg, Function4 function4);

    boolean LJIILLIIL();

    boolean LJIIZILJ();

    String LJIJ();

    void LJIJI(FragmentActivity fragmentActivity, IMGuessFacialFragment iMGuessFacialFragment, String str, SurfaceView surfaceView, String str2, IMGuessFacialFragment$recognizeSenseMsgCallback$1 iMGuessFacialFragment$recognizeSenseMsgCallback$1);

    void LJIJJ(Activity activity, Message message, BaseContent baseContent);

    String LJIJJLI();

    void LJIL(Activity activity, InterfaceC560800LsJ interfaceC560800LsJ, Intent intent);

    int LJJ();

    void LJJI(Activity activity, String str, Long l, Integer num, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    boolean LJJIFFI();

    String LJJII();

    void LJJIII(Context context, String str, String str2, String str3, Function1<? super Pair<Boolean, String>, Unit> function1);

    void LJJIIJ(Context context, String str, String str2, String str3, Function0 function0, Function1 function1);

    boolean LJJIIJZLJL(String str, String str2);

    void LJJIIZ(Activity activity, C543160LBv c543160LBv, C0LC3 c0lc3);

    String LJJIIZI();

    void LJJIJ(FragmentActivity fragmentActivity, C19XI c19xi);

    boolean LJJIJIIJI();

    C515730K4i LJJIJIIJIL(String str, String str2);

    boolean LJJIJIL();

    int LJJIJL(String str, String str2, String str3);

    String LJJIJLIJ();

    IExternalService LJJIL();

    String LJJIZ();

    void LJJJ(FragmentActivity fragmentActivity, IMGuessFacialFragment iMGuessFacialFragment, FaceFeaturePickMessage faceFeaturePickMessage);

    boolean LJJJI();

    void LJJJIL(Context context, String str, Function1<? super String, Unit> function1);

    String LJJJJ();

    String LJJJJI();

    int LJJJJIZL();

    void LJJJJJ(FragmentActivity fragmentActivity, SingleSessionInfo singleSessionInfo, C413690G3w c413690G3w);

    void LJJJJJL(int i, Activity activity, Aweme aweme);

    void LJJJJL(MediaChooseActivity mediaChooseActivity, ArrayList arrayList, Map map);

    Map LJJJJLI(IconInfo iconInfo);

    void LJJJJLL();

    MediaModel LJJJJZ(InterfaceC560800LsJ interfaceC560800LsJ);

    boolean abHitCameraScan();

    void getImVideoFirstFramePath(String str, String str2, int i, int i2, Function1<? super Boolean, Unit> function1);

    void initBDUploadSDKConfigDir();

    boolean isLivePhoto(String str);

    void launchStoryRecordActivity(Context context, Intent intent);

    void showFlashbackCloseNotice(Activity activity);

    void startEditPageForAlbum(Activity activity, IMStartEditPageParam iMStartEditPageParam, String str);

    void startRecognizeSenseShoot(Activity activity, IMRecognizeSenseEntryData iMRecognizeSenseEntryData);

    boolean stopBenchmark();
}

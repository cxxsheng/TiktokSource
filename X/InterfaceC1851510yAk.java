package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0yAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1851510yAk {
    int LIZ(String str);

    C1759510vmM LIZIZ(ViewStub viewStub, boolean z, int i, boolean z2);

    String LIZJ(String str);

    boolean LIZLLL();

    boolean LJ(Aweme aweme);

    boolean LJFF();

    boolean LJI();

    void LJII(String str);

    boolean LJIIIIZZ(Aweme aweme);

    boolean LJIIIZ();

    String LJIIJ(String str);

    void LJIIJJI();

    void LJIIL(List<? extends InterfaceC1390080mAV> list);

    Integer LJIILIIL(String str);

    int LJIILJJIL();

    boolean LJIILL();

    boolean LJIILLIIL(Aweme aweme);

    String LJIIZILJ();

    void LJIJ(Object obj, IconInfo iconInfo);

    int LJIJI(Context context, boolean z);

    String LJIJJ(Integer num);

    int LJIJJLI();

    boolean LJIL();

    String LJJ(int i, int i2, TextView textView, String str);

    NotesInfo LJJI(Bundle bundle);

    boolean LJJIFFI(TextView textView, String str, int i);

    void LJJII(Object obj, BaseInfo baseInfo, String str, Function0 function0);

    void LJJIII(String str, View view, View view2, View view3, Boolean bool, Boolean bool2);

    void LJJIIJ(Integer num, String str, String str2, String str3, String str4, String str5);

    int LJJIIJZLJL();

    void LJJIIZ();

    void LJJIIZI(TopOnlineRecyclerView topOnlineRecyclerView);

    void LJJIJ();

    InterfaceC1853100yDJ LJJIJIIJI(Object obj, LifecycleOwner lifecycleOwner, Function0 function0, View view, AppCompatTextView appCompatTextView, RemoteImageView remoteImageView);

    boolean LJJIJIIJIL();

    int LJJIJIL();

    boolean LJJIJL();

    void LJJIJLIJ();

    boolean LJJIL();

    String LJJIZ();

    InterfaceC1853100yDJ LJJJ(Object obj, LifecycleOwner lifecycleOwner, View view, Function0 function0);

    void LJJJI(InterfaceC1853090yDI interfaceC1853090yDI);

    void LJJJIL();

    long LJJJJ();

    String LJJJJI(InterfaceC1390080mAV interfaceC1390080mAV);

    Integer LJJJJIZL(String str);

    void LJJJJJ(Object obj);

    int LJJJJJL(InterfaceC1390080mAV interfaceC1390080mAV);

    GradientDrawable LJJJJL(int i, Context context);

    void LJJJJLI(LottieAnimationView lottieAnimationView, AnimatorSet animatorSet);

    boolean LJJJJLL(Integer num);

    boolean LJJJJZ(View view, BaseInfo baseInfo);

    boolean LJJJJZI(boolean z);

    void LJJJLIIL(BaseResponse baseResponse);

    void LJJJLL(InterfaceC1853090yDI interfaceC1853090yDI);

    boolean LJJJLZIJ();

    Map<String, String> LJJJZ(String str);

    boolean LJJL();

    boolean LJJLI();

    String LJJLIIIIJ(String str);

    void LJJLIIIJ(BaseInfo baseInfo, String str);

    int LJJLIIIJILLIZJL();

    boolean LJJLIIIJJI();

    boolean LJJLIIIJJIZ();

    String LJJLIIIJL();

    int LJJLIIIJLJLI(BaseInfo baseInfo);

    boolean LJJLIIIJLLLLLLLZ(InterfaceC1390080mAV interfaceC1390080mAV);

    void LJJLIIJ();

    InterfaceC1853080yDH LJJLIL(Object obj, Context context, ViewStub viewStub, String str, User user, String str2, CircleImageView circleImageView, RemoteImageView remoteImageView, View view, View view2, Function0 function0);

    void LJJLJ(View view);

    String LJJLJLI(InterfaceC1390080mAV interfaceC1390080mAV);

    void LJJLL();

    void LJJZ(View view, BaseInfo baseInfo);

    String getCircleType(String str);

    int getNewMomentColorByUidWithScopeCheck(String str);
}

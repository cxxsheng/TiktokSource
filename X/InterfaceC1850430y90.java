package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.WeakHandler;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0y90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1850430y90 {
    boolean LIZ();

    void LIZIZ(Context context, Bundle bundle);

    C1854540yFd LIZJ();

    void LIZLLL();

    void LJ();

    C539670KzK LJFF(Activity activity, Fragment fragment, WeakHandler weakHandler, InterfaceC2201251Aym interfaceC2201251Aym);

    User LJI(Object obj);

    void LJII();

    String LJIIIIZZ(IMUser iMUser, Context context);

    boolean LJIIIZ(User user);

    boolean LJIIJ();

    void LJIIJJI();

    void LJIIL();

    Integer LJIILIIL(Object obj);

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL();

    void LJIIZILJ();

    void LJIJ();

    void LJIJI(FragmentActivity fragmentActivity, User user, WeakHandler weakHandler, String str);

    void LJIJJ();

    void LJIJJLI();

    void LJIL(String str, Activity activity, Video video, Function1 function1, Function0 function0);

    void LJJ();

    AbstractC1023460cdB<Aweme, FeedItemList> LJJI(AwemeListCategoryStub awemeListCategoryStub);

    void LJJIFFI();

    void LJJII();

    void LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL();

    void LJJIIZ();

    void LJJIIZI();

    long LJJIJ();

    void LJJIJIIJI(Activity activity, GroupAvatarEditBottomDialog groupAvatarEditBottomDialog, View view, InterfaceC2201231Ayk interfaceC2201231Ayk);

    boolean LJJIJIIJIL();

    void LJJIJIL();

    void LJJIJL(TransmitHandler transmitHandler, String str, String str2, int i);

    boolean LJJIJLIJ(User user);

    void LJJIL();

    void LJJIZ();

    Single LJJJ();

    boolean LJJJI();

    void LJJJIL(Map<String, String> map, JSONObject jSONObject);

    void LJJJJ();

    AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2);
}

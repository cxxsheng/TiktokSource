package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewStub;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0xH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1817040xH9 {
    String LIZ();

    DialogFragment LIZIZ(Activity activity);

    int LIZJ(String str);

    void LIZLLL(long j, String str, Function1 function1);

    boolean LJ();

    void LJFF(String str, Function1<? super Boolean, Unit> function1);

    Pair<Boolean, String> LJI(long j);

    void LJII(LifecycleOwner lifecycleOwner, ViewStub viewStub);

    void LJIIIIZZ(Context context, int i, String str, String str2, String str3, String str4);

    Map LJIIIZ(List list);

    void LJIIJ(C1820140xM9 c1820140xM9);

    Fragment LJIIJJI(Activity activity, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, Function1 function1, Bundle bundle);

    String LJIIL(C1821260xNx c1821260xNx);

    long LJIILIIL();

    void LJIILJJIL(XrAvCallActivity xrAvCallActivity, String str, Function1 function1);

    void LJIILL(List list, C1757200vid c1757200vid);

    void LJIILLIIL(AvatarImageView avatarImageView, String str);

    void LJIIZILJ();

    void LJIJ(long j, String str, String str2, Function1 function1);

    void LJIJI(Context context, Long l, String str, String str2);

    String LJIJJ(Context context, String str, String str2, boolean z);

    void LJIJJLI(String str, String str2, InterfaceC1837660xoP<C1824700xTV> interfaceC1837660xoP);

    void LJIL(C1816760xGh c1816760xGh);

    String LJJ(long j);

    boolean LJJI();

    Boolean LJJIFFI(Emoji emoji, String str);

    Long LJJII(String str);

    void LJJIII(String str);

    void LJJIIJ();

    void LJJIIJZLJL(String str, String str2, C1813210xAy c1813210xAy);

    void LJJIIZ(C1821260xNx c1821260xNx, String str, C1817600xI3 c1817600xI3);

    void LJJIIZI(Activity activity, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, Function1 function1, Bundle bundle);

    void LJJIJ(String str, String str2, C1817810xIO c1817810xIO);

    void LJJIJIIJI(String str, Function1<? super Long, Unit> function1);

    void LJJIJIIJIL(Context context, String str, String str2, String str3, boolean z, String str4, InterfaceC1820380xMX interfaceC1820380xMX);

    void LJJIJIL(String str);

    void LJJIJL(long j, String str);

    int LJJIJLIJ(C1821260xNx c1821260xNx);

    void LJJIL(Context context, String str, String str2, Function1 function1, boolean z);

    String getUidFromConversationId(String str);

    boolean isPersonalRecommendOn();
}

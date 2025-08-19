package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.15vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20716215vB {
    void LIZ(ImSocialEffectModel imSocialEffectModel, List<ImSocialRequestType> list, Function1<? super C970110bF8, Unit> function1);

    void LIZIZ(boolean z);

    void LIZJ(InterfaceC1277160jEN interfaceC1277160jEN);

    Map<String, String> LIZLLL(Aweme aweme);

    void LJ(int i, boolean z);

    String LJFF(int i);

    boolean LJI();

    boolean LJII(String str);

    void LJIIIIZZ(String str, boolean z, int i, String str2, VideoHighLightIds videoHighLightIds);

    boolean LJIIIZ(ShareAwemeContent shareAwemeContent);

    long LJIIJ();

    long LJIIJJI();

    void LJIIL();
}

package X;

import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.utils.DrawToNextReason;
import com.bytedance.android.livesdk.chatroom.utils.LiveInnerFeedHelper;
import com.bytedance.android.livesdk.chatroom.wornhole.Wormhole;
import com.bytedance.android.livesdk.live.LiveInnerCommonController;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.widget.LiveSwipeRefreshLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ae2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271670Ae2 extends LiveContext {
    public AbstractC272200Aet LIZJ;
    public C275840Akl LIZLLL;
    public LiveVerticalViewPager LJ;
    public C275340Ajx LJFF;
    public LiveSwipeRefreshLayout LJI;
    public C277150Ams LJII;
    public IAutoPageChangeManager LJIIIIZZ;
    public IOverScrollDecor LJIIIZ;
    public InterfaceC272670Afe LJIIJ;
    public int LJIIJJI;
    public int LJIIL = -1;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;
    public final C273910Ahe LJIJI;
    public final C277870Ao2 LJIJJ;
    public final C276250AlQ LJIJJLI;
    public final LiveInnerFeedHelper LJIL;
    public int LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public final LiveInnerCommonController LJJII;
    public C279290AqK LJJIII;
    public C04ZS LJJIIJ;
    public final List<? extends Room> LJJIIJZLJL;
    public InterfaceC275220Ajl LJJIIZ;
    public InterfaceC912780Zkf LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public int LJJIJIL;
    public final Wormhole LJJIJL;
    public int LJJIJLIJ;
    public DrawToNextReason LJJIL;
    public String LJJIZ;
    public final PublishSubject<Boolean> LJJJ;
    public C278300Aoj LJJJI;
    public C275360Ajz LJJJIL;

    public final AbstractC272200Aet LIZLLL() {
        return this.LIZJ;
    }

    public final C04ZS LJ() {
        return this.LJJIIJ;
    }

    public C271670Ae2() {
        C273910Ahe value = C273560Ah5.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJIJI = value;
        this.LJIJJ = new C277870Ao2();
        this.LJIJJLI = new C276250AlQ();
        this.LJIL = new LiveInnerFeedHelper();
        this.LJJI = -1;
        this.LJJII = new LiveInnerCommonController();
        this.LJJIIJZLJL = new ArrayList();
        this.LJJIJ = true;
        this.LJJIJL = new Wormhole();
        this.LJJIL = DrawToNextReason.OTHERS;
        this.LJJIZ = "";
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJJJ = publishSubjectCreate;
    }
}

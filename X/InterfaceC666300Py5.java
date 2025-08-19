package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.message.model.RadioGiftCommentMessage;
import com.bytedance.android.livesdkapi.service.MessageHub;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Py5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC666300Py5 {
    int LJJLIIIJLJLI();

    void LJJLIIIJLLLLLLLZ(List<? extends ILinkPlayerInfoBridge> list);

    C664610PvM LJJLIIJ();

    void LJJLIL(List<? extends LinkmicPositionItem> list);

    List<C0CI6> LJJLJ();

    List<C0CI6> LJJLJLI();

    void LJJLL(C664610PvM c664610PvM);

    BehaviorSubject<C664610PvM> LJJZ();

    List<LinkmicPositionItem> LJJZZI();

    void LJJZZIII(IRoomTextBgMessage iRoomTextBgMessage);

    void LJL(C666110Pxm c666110Pxm);

    Map<String, C0CIO> LJLI();

    BehaviorSubject<C666110Pxm> LJLIIIL();

    void LJLIIL(C0Q85 c0q85);

    BehaviorSubject<ConcurrentHashMap<String, C0CIO>> LJLIL();

    void LJLILLLLZI(C0Q85 c0q85);

    void LJLJI(RadioGiftCommentMessage radioGiftCommentMessage);

    void LJLJJI(String str, C0CIO c0cio);

    BehaviorSubject<List<C0CI6>> LJLJJL();

    BehaviorSubject<List<LinkmicPositionItem>> LJLJJLL();

    BehaviorSubject<List<C0CI6>> LJLJL();

    MessageHub getMessageHub();

    C666110Pxm getRoomState();
}

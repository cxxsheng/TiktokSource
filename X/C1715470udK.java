package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImEnterChatPreloadVhWhiteListSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715470udK implements InterfaceC1715540udR<String> {
    public static final Map<Integer, Integer> LIZ;

    @Override // X.InterfaceC1715540udR
    public final String name() {
        return "viewHolder_preLoader";
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(8, Integer.valueOf(UExKt.LIZIZ(266)));
        linkedHashMap.put(7, Integer.valueOf(UExKt.LIZIZ(37)));
        linkedHashMap.put(5, Integer.valueOf(UExKt.LIZIZ(168)));
        linkedHashMap.put(73, Integer.valueOf(UExKt.LIZIZ(60)));
        linkedHashMap.put(77, Integer.valueOf(UExKt.LIZIZ(266)));
        linkedHashMap.put(30, Integer.valueOf(UExKt.LIZIZ(266)));
        linkedHashMap.put(27, Integer.valueOf(UExKt.LIZIZ(266)));
        linkedHashMap.put(83, Integer.valueOf(UExKt.LIZIZ(64)));
        linkedHashMap.put(1, Integer.valueOf(UExKt.LIZIZ(24)));
        linkedHashMap.put(15, Integer.valueOf(UExKt.LIZIZ(168)));
        linkedHashMap.put(85, Integer.valueOf(UExKt.LIZIZ(99)));
        LIZ = linkedHashMap;
    }

    @Override // X.InterfaceC1715540udR
    public final ActionMultiThreadMode LIZIZ(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return ActionMultiThreadMode.MULTI;
    }

    @Override // X.InterfaceC1715540udR
    public final boolean LIZLLL(Conversation conversation, String str) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return true;
    }

    @Override // X.InterfaceC1715540udR
    public final boolean LIZ(Conversation conversation, List input, String str, PreloadScene scene) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PreloadScene.COLD_START) {
            return false;
        }
        return C1748690vUu.LIZIZ(input);
    }

    @Override // X.InterfaceC1715540udR
    public final String LIZJ(Conversation conversation, List input, String str, PreloadScene scene) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(scene, "scene");
        NitaPreloader.LIZIZ.getClass();
        Lazy lazy = NitaPreloader.LJ;
        Object copyOnWriteArrayList = ((Map) lazy.getValue()).get(conversation.getConversationId());
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            ((Map) lazy.getValue()).put(conversation.getConversationId(), copyOnWriteArrayList);
        }
        ArrayList arrayList = new ArrayList();
        try {
            int i = 0;
            for (Object obj : input) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Message message = (Message) obj;
                SplitDataEx<?> splitDataExLIZIZ = C1715240ucx.LIZ.LIZIZ(message);
                if (i < 12 && ArraysKt___ArraysKt.contains((int[]) ImEnterChatPreloadVhWhiteListSetting.LIZIZ.getValue(), message.getMsgType())) {
                    arrayList.addAll(C1731240v2l.LIZIZ(message, splitDataExLIZIZ, (List) copyOnWriteArrayList));
                }
                i = i2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.pre1.biz.vha", "act", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the exception preload layoutId  ");
            sb.append(e);
            IMLog.e("PreloadViewHolderTag", StringBuilderCache.release(sb));
        }
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        NitaPreloader.LIZIZ.getClass();
        C934840aKF c934840aKF = new C934840aKF(intArray, (NitaViewFactory) NitaPreloader.LJI.getValue());
        Nita nita = Nita.INSTANCE;
        nita.addNitaView(c934840aKF);
        Context contextLIZJ = C1865790yXm.LIZJ();
        if (contextLIZJ == null) {
            contextLIZJ = C1740710vI2.LJ();
        }
        if (contextLIZJ instanceof FragmentActivity) {
            contextLIZJ = ZoomUtils.LJIILJJIL((FragmentActivity) contextLIZJ, C1846950y3O.LIZ);
        }
        if (contextLIZJ == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        Intrinsics.checkNotNull(contextLIZJ);
        Context contextLIZ = C1711140uWL.LIZ(contextLIZJ);
        PlatformAbility.LIZIZ.getAwemeMain().T0();
        WeakReference<C12ZZ> weakReference = new WeakReference<>(new C12ZZ(contextLIZ, R.style.__res_0x7f1200b0));
        NitaPreloader.LJFF = weakReference;
        nita.preCreateView("chat_room_vh_layout", 1, weakReference.get());
        return null;
    }
}

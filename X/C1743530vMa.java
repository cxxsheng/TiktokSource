package X;

import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.ABAddEmojiUploadOpt;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONException;

/* renamed from: X.0vMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743530vMa {
    public final List<MediaModel> LIZ;
    public final Map<String, String> LIZIZ;
    public final List<C1743540vMb> LIZJ;
    public final AtomicBoolean LIZLLL;
    public final PublishSubject<C0M5J> LJ;
    public final C1743580vMf LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;

    public final void LIZLLL() throws JSONException {
        String str;
        String str2;
        String str3;
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
            this.LJ.onNext(C0M5K.LIZ);
            this.LJ.onComplete();
            return;
        }
        this.LJ.onNext(C0M5L.LIZ);
        this.LJFF.LIZ = SystemClock.uptimeMillis();
        this.LJI = this.LIZ.size();
        if (ABAddEmojiUploadOpt.LIZ()) {
            ImTask.callInBackground("BatchCustomEmojiUploadTask calculate md5", new ACallableS421S0100000_34(this, 35));
            return;
        }
        List<MediaModel> list = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            PhotoParam photoParamConvertToPhotoParam$default = MediaModel.convertToPhotoParam$default((MediaModel) it.next(), false, 1, null);
            C1743540vMb c1743540vMb = new C1743540vMb(this, photoParamConvertToPhotoParam$default);
            ((ArrayList) this.LIZJ).add(c1743540vMb);
            arrayList.add(new Pair(photoParamConvertToPhotoParam$default, c1743540vMb));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            pair.getSecond().getClass();
            System.currentTimeMillis();
            C1744740vOX.LIZ((PhotoParam) pair.getFirst(), (InterfaceC558330LoK) pair.getSecond(), false);
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            Map<String, String> map = this.LIZIZ;
            if (map != null) {
                str = map.get("enter_from");
            } else {
                str = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("enter_from", str);
            Map<String, String> map2 = this.LIZIZ;
            if (map2 != null) {
                str2 = map2.get(Scene.SCENE_SERVICE);
            } else {
                str2 = null;
            }
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str2);
            c1849320y7D.LJJIFFI("emoji_type", "original");
            c1849320y7D.LJJIFFI("enter_method", "click_plus");
            Map<String, String> map3 = this.LIZIZ;
            if (map3 != null) {
                str3 = map3.get("chat_type");
            } else {
                str3 = null;
            }
            c1849320y7D.LJJIFFI("chat_type", str3);
            C1866710yZG.LJFF("favorite_emoji", c1849320y7D.builder());
        }
    }

    public final void LJ() {
        Integer num;
        if (this.LIZLLL.get()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        int i = 0;
        while (it.hasNext()) {
            C1743540vMb c1743540vMb = (C1743540vMb) it.next();
            int i2 = c1743540vMb.b;
            if (i2 > 0) {
                if (i2 == 1) {
                    i++;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryBatchCreate task");
                sb.append(c1743540vMb.a.getPath());
                sb.append(",state=");
                sb.append(c1743540vMb.b);
                IMLog.LIZ(StringBuilderCache.release(sb));
                return;
            }
        }
        if (this.LJIIIIZZ) {
            IMLog.LIZJ("already uploadComplete");
            return;
        }
        this.LJIIIIZZ = true;
        this.LJFF.LIZIZ = SystemClock.uptimeMillis();
        this.LJII = i;
        int i3 = this.LJI;
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        while (it2.hasNext()) {
            C1743540vMb c1743540vMb2 = (C1743540vMb) it2.next();
            if (c1743540vMb2.b == 3 && (num = c1743540vMb2.h) != null && num.intValue() == 1) {
                i3--;
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(this.LJI, "total_count");
        C1743580vMf c1743580vMf = this.LJFF;
        c1849320y7D.LJIJJLI(c1743580vMf.LIZIZ - c1743580vMf.LIZ, "total_duration");
        c1849320y7D.LJIL(this.LJII, "success_count");
        c1849320y7D.LJIL(i3, "valid_upload_count");
        C1866710yZG.LJFF("im_batch_upload_emoji_image", c1849320y7D.builder());
        if (i == 0) {
            C1745020vOz.LIZJ(C1740710vI2.LIZJ(), LIZ(1, -1), 12);
            LIZJ(false);
            this.LJ.onNext(C0M5K.LIZ);
            this.LJ.onComplete();
            return;
        }
        ImTask.callInBackground("BatchCustomEmojiUploadTask_tryBatchCreate", new ACallableS421S0100000_34(this, 36)).continueWith(new AContinuationS679S0100000_34(this, 21), Task.UI_THREAD_EXECUTOR);
    }

    public static String LIZIZ(int i) {
        String string = C1740710vI2.LIZJ().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LIZJ(boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        this.LJFF.LIZJ = SystemClock.uptimeMillis();
        if (z) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            C1743580vMf c1743580vMf = this.LJFF;
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJIJJLI(c1743580vMf.LIZJ - c1743580vMf.LIZIZ, "duration");
            c1849320y7D.LJIL(this.LJI, "total_count");
            c1849320y7D.LJIL(0, "succeed");
            c1849320y7D.LJIL(0, "success_count");
            C1866710yZG.LJFF("im_batch_set_emoji", c1849320y7D.builder());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJIL(this.LJI, "count");
        C1743580vMf c1743580vMf2 = this.LJFF;
        c1849320y7D2.LJIJJLI(c1743580vMf2.LIZJ - c1743580vMf2.LIZ, "duration");
        C1866710yZG.LJFF("im_batch_generate_emoji_summary", c1849320y7D2.builder());
        Map<String, String> map = this.LIZIZ;
        if (map != null) {
            str = map.get(Scene.SCENE_SERVICE);
        } else {
            str = null;
        }
        Map<String, String> map2 = this.LIZIZ;
        if (map2 != null) {
            str2 = map2.get("chat_type");
        } else {
            str2 = null;
        }
        Iterator<Integer> it = new IntRange(1, this.LJI).iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D3.LJJIFFI("emoji_type", "original");
            c1849320y7D3.LJJIFFI(Scene.SCENE_SERVICE, str);
            c1849320y7D3.LJJIFFI("chat_type", str2);
            Map<String, String> map3 = this.LIZIZ;
            if (map3 != null) {
                str3 = map3.get("conversation_id");
            } else {
                str3 = null;
            }
            c1849320y7D3.LJJIFFI("conversation_id", str3);
            c1849320y7D3.LJJIFFI("status", "other_fail");
            String str7 = "click_plus";
            if (ABIMEmojiMobOpt.LIZ()) {
                Map<String, String> map4 = this.LIZIZ;
                if (map4 != null) {
                    str4 = map4.get("mob_enter_from");
                } else {
                    str4 = null;
                }
                InterfaceC1739030vFK mobService = IMInternalProxy.get().getMobService();
                if (str4 == null) {
                    str4 = "chat";
                }
                Map<String, String> map5 = this.LIZIZ;
                if (map5 != null && (str6 = map5.get("collect_emoji_enter_method")) != null) {
                    str7 = str6;
                }
                C1711430uWo c1711430uWoLIZ = mobService.LIZ("favorite_emoji_add_confirm", str4, str7);
                Map<String, String> map6 = this.LIZIZ;
                if (map6 != null && (str5 = map6.get("conversation_id")) != null) {
                    c1711430uWoLIZ.LJ(IMInternalProxy.get().getMobService().LJFF(str5));
                }
                c1711430uWoLIZ.LIZLLL(c1849320y7D3.builder());
                c1711430uWoLIZ.report();
            } else {
                c1849320y7D3.LJJIFFI("enter_from", str);
                c1849320y7D3.LJJIFFI("enter_method", "click_plus");
                C1866710yZG.LJFF("favorite_emoji_add_confirm", c1849320y7D3.builder());
            }
        }
        Iterator<Integer> it2 = new IntRange(1, this.LJI).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            if (iNextInt <= ((ArrayList) this.LIZJ).size()) {
                C1743540vMb c1743540vMb = (C1743540vMb) ((ArrayList) this.LIZJ).get(iNextInt - 1);
                InterfaceC559030LpS interfaceC559030LpSLIZLLL2 = C1866710yZG.LIZLLL();
                if (c1743540vMb.b == 1) {
                    C1849320y7D c1849320y7D4 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
                    c1849320y7D4.LJIL(-106, "error_code");
                    c1849320y7D4.LJIL(2, "phase");
                    c1849320y7D4.LJJIFFI("error_msg", "batch_create_error");
                } else {
                    C1849320y7D c1849320y7D5 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
                    c1849320y7D5.LJIJJLI(c1743540vMb.e, "error_code");
                    c1849320y7D5.LJIL(1, "phase");
                    c1849320y7D5.LJJIFFI("error_msg", c1743540vMb.f);
                    c1849320y7D5.LJJIFFI("source", c1743540vMb.g);
                    c1849320y7D5.LJI(c1743540vMb.h, "stage");
                }
                C1866710yZG.LJFF("batch_add_self_emoji_error", ((C1849320y7D) interfaceC559030LpSLIZLLL2).builder());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1743530vMa(List<? extends MediaModel> list, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new AtomicBoolean(false);
        PublishSubject<C0M5J> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        this.LJFF = new C1743580vMf();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(int r7, int r8) {
        /*
            r6 = this;
            r1 = 0
            r5 = 2131836574(0x7f113e9e, float:1.9306319E38)
            r4 = 1
            if (r7 == r4) goto L4b
            r3 = 2131836573(0x7f113e9d, float:1.9306317E38)
            r2 = 3
            r0 = 2
            if (r7 == r0) goto L25
            if (r7 == r2) goto L15
            java.lang.String r0 = LIZIZ(r5)
            return r0
        L15:
            if (r8 == r4) goto L21
            if (r8 == r0) goto L1c
            r5 = 2131836575(0x7f113e9f, float:1.930632E38)
        L1c:
            java.lang.String r0 = LIZIZ(r5)
            return r0
        L21:
            r5 = 2131836573(0x7f113e9d, float:1.9306317E38)
            goto L1c
        L25:
            int r1 = r6.LJI
            int r0 = r6.LJII
            if (r1 != r0) goto L37
            if (r8 == 0) goto L2f
            if (r8 != r2) goto L37
        L2f:
            r3 = 2131836580(0x7f113ea4, float:1.930633E38)
        L32:
            java.lang.String r0 = LIZIZ(r3)
            return r0
        L37:
            r0 = 6
            if (r8 == r0) goto L2f
            r0 = 5
            if (r8 == r0) goto L47
            r0 = 4
            if (r8 != r0) goto L44
            r3 = 2131836578(0x7f113ea2, float:1.9306327E38)
            goto L32
        L44:
            if (r8 != r4) goto L47
            goto L32
        L47:
            r3 = 2131836577(0x7f113ea1, float:1.9306325E38)
            goto L32
        L4b:
            java.util.List<X.0vMb> r0 = r6.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 != r4) goto L7d
            java.util.List<X.0vMb> r0 = r6.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            X.0vMb r0 = (X.C1743540vMb) r0
            long r3 = r0.e
            r1 = -3
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L6f
            r0 = 2131836594(0x7f113eb2, float:1.930636E38)
            java.lang.String r0 = LIZIZ(r0)
            return r0
        L6f:
            r1 = -4
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L7d
            r0 = 2131836593(0x7f113eb1, float:1.9306357E38)
            java.lang.String r0 = LIZIZ(r0)
            return r0
        L7d:
            java.lang.String r0 = LIZIZ(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1743530vMa.LIZ(int, int):java.lang.String");
    }
}

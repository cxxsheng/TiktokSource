package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1IEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384141IEn {
    public static void LIZIZ(PadElementPacker padElementPacker) {
        if (padElementPacker.LJI().isEmpty()) {
            return;
        }
        Iterator<Aweme> it = padElementPacker.LJI().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Aweme next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            padElementPacker.getList().addFirst(next);
        }
        padElementPacker.LJIILIIL();
    }

    public static C1CY7 LIZ(PadElementPacker padElementPacker, InterfaceC2384161IEp padPackState, String str) {
        int size;
        Object next;
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(padPackState, "padPackState");
        ArrayList arrayList = new ArrayList();
        int iLJIIL = padElementPacker.LJIIL(padPackState);
        if (padElementPacker.getList().size() < iLJIIL) {
            if (!padElementPacker.LIZIZ() && padElementPacker.LIZ() % 2 == 0 && padElementPacker.getList().size() % 2 != 0) {
                size = padElementPacker.getList().size() - 1;
            } else {
                size = padElementPacker.getList().size();
            }
        } else {
            size = iLJIIL;
        }
        for (int i = 0; i < size; i++) {
            Aweme awemePoll = padElementPacker.getList().poll();
            if (awemePoll != null) {
                ChanFeedVideoStruct chanFeedVideoStruct = awemePoll.chanFeedVideo;
                if (chanFeedVideoStruct == null) {
                    chanFeedVideoStruct = new ChanFeedVideoStruct();
                }
                CharSequence charSequence = (CharSequence) awemePoll.getOtherParam("pad_card_type");
                if (charSequence == null || charSequence.length() == 0) {
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        strLJIIIIZZ = str;
                    } else {
                        strLJIIIIZZ = padElementPacker.LJIIIIZZ(padPackState);
                    }
                    awemePoll.putOtherParams("pad_card_type", strLJIIIIZZ);
                }
                awemePoll.chanFeedVideo = chanFeedVideoStruct;
                arrayList.add(awemePoll);
            }
        }
        padElementPacker.LJI().addAll(arrayList);
        if (iLJIIL == size) {
            return new C1CY7(arrayList, C2384201IEt.LIZ);
        }
        if (!Intrinsics.areEqual(padElementPacker.LJFF(), padElementPacker.getKey())) {
            int i2 = iLJIIL - size;
            if (padElementPacker.LJFF() == null) {
                if (padElementPacker.LJIIIZ()) {
                    arrayList.clear();
                }
                return new C1CY7(arrayList, new C1920250zxc(padElementPacker.LJIIIZ()));
            }
            C1920240zxb c1920240zxb = new C1920240zxb(padElementPacker.getKey(), i2);
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_ml_video_channel_pad_v1_repository_pack_base_PadElementPacker = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_pad_v1_repository_pack_base_PadElementPacker(false);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_pad_v1_repository_pack_base_PadElementPacker, "getServices(...)");
            Iterator it = setCom_ss_android_ugc_aweme_ml_video_channel_pad_v1_repository_pack_base_PadElementPacker.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((PadElementPacker) next).getKey(), padElementPacker.LJFF())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PadElementPacker padElementPacker2 = (PadElementPacker) next;
            if (padElementPacker2 == null) {
                return new C1CY7(arrayList, c1920240zxb);
            }
            C1CY7 c1cy7LJIILJJIL = padElementPacker2.LJIILJJIL(c1920240zxb, padElementPacker.LJIIIIZZ(padPackState));
            Iterator<T> it2 = c1cy7LJIILJJIL.LIZ.iterator();
            while (it2.hasNext()) {
                padElementPacker.LJ((Aweme) it2.next());
            }
            arrayList.addAll(c1cy7LJIILJJIL.LIZ);
            ArrayList<Aweme> arrayListLJI = padElementPacker.LJI();
            arrayListLJI.clear();
            arrayListLJI.addAll(arrayList);
            if (c1cy7LJIILJJIL.LIZ.isEmpty()) {
                padElementPacker.LIZLLL();
            }
            InterfaceC2384161IEp interfaceC2384161IEp = c1cy7LJIILJJIL.LIZIZ;
            C2384201IEt c2384201IEt = C2384201IEt.LIZ;
            if (Intrinsics.areEqual(interfaceC2384161IEp, c2384201IEt)) {
                return new C1CY7(arrayList, c2384201IEt);
            }
            if (padElementPacker.LJIIIZ()) {
                arrayList.clear();
            }
            return new C1CY7(arrayList, new C1920250zxc(padElementPacker.LJIIIZ()));
        }
        throw new Error("error: loop depend");
    }
}

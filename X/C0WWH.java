package X;

import Y.AConsumerS107S0100000_20;
import com.bytedance.oscar.api.director.AccountInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0WWH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WWH {
    public static void LIZ(final String str, final int i, C0WWK c0wwk) {
        Observable.create(new ObservableOnSubscribe<AccountInfo>() { // from class: X.0WWF
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
            
                if (r1 != null) goto L29;
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x00c6, code lost:
            
                if (r1 != null) goto L53;
             */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00ce  */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<com.bytedance.oscar.api.director.AccountInfo> r10) {
                /*
                    Method dump skipped, instructions count: 252
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0WWF.subscribe(io.reactivex.ObservableEmitter):void");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(c0wwk, 12), new AConsumerS107S0100000_20(c0wwk, 13));
    }
}

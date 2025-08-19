package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D47, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D47 extends C1D48<C1D4S> {
    public C1D3W LJIIIZ;

    @Override // X.C1D48
    public final void LJFF() {
        if (this.LIZLLL.length() > 0) {
            getClass();
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJIIIIZZ("", "show_cache");
            this.LJ = true;
        }
    }

    @Override // X.C1D4F
    public final void LIZIZ(C1D4W c1d4w) {
        String string;
        this.LIZIZ.LJIIJJI(this);
        this.LJ = false;
        String str = "";
        if (c1d4w != null && (string = c1d4w.LIZ().getString("hide_type")) != null) {
            str = string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide-");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1D4H.LIZLLL(this, msg);
        C1D48.LIZLLL(this, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D47(C2254101D4j mobHelper, FTDHandlerManager processor) {
        super(mobHelper, processor);
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LJIIIZ = new C1D3W(false, false, 15);
    }

    @Override // X.C1D4F
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final void LIZJ(C1D4S data, Function1<? super FTDShowResult, Unit> handlerCallback) {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handlerCallback, "handlerCallback");
        FTDSimpleUser fTDSimpleUser = data.LIZIZ;
        String strLIZ = C1D4H.LIZ(data);
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1D4H.LIZLLL(this, "empty user or id return");
            handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
            return;
        }
        if (Intrinsics.areEqual(fTDSimpleUser, this.LJII)) {
            C1D4H.LIZLLL(this, "same stashed info return");
            handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
            return;
        }
        if (fTDSimpleUser.getAvatarThumb() == null) {
            C1D4H.LIZLLL(this, "empty user return");
            handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
            return;
        }
        String itemId = fTDSimpleUser.getItemId();
        if (itemId != null) {
            if (itemId.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && data.LIZJ.LIZJ) {
            if (itemId != null) {
                if (VideoRecordDataSource.LJFF.contains(itemId)) {
                    C1D4H.LIZLLL(this, "item already read return");
                    handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
                    return;
                }
                if (itemId != null) {
                    C1D4H.LIZLLL(this, "same item return");
                    handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
                    return;
                }
            }
        } else if (itemId != null && itemId.length() != 0 && this.LIZJ.contentEquals(itemId)) {
            C1D4H.LIZLLL(this, "same item return");
            handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
            return;
        }
        this.LJIIIZ = data.LIZJ;
        this.LJII = fTDSimpleUser;
        this.LJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show internal local stashed info = ");
        sb.append(this.LJII);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1D4H.LIZLLL(this, msg);
        LJ(fTDSimpleUser, strLIZ, data.LIZJ.LIZ, handlerCallback);
    }
}

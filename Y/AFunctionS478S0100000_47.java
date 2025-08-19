package Y;

import X.C2216091Bhc;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.exception.ReaderException;
import com.dragon.reader.lib.model.DataResult;
import com.dragon.reader.lib.parserlevel.StreamParseCallback;
import com.dragon.reader.lib.parserlevel.StreamParseResult;
import com.dragon.reader.lib.parserlevel.model.ContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.StreamContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.parserlevel.model.page.InterceptPageData;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.task.v2.LayoutTaskV2;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AFunctionS478S0100000_47 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$12(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$13(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        return ((Function1) aFunctionS478S0100000_47.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            case 9:
                return apply$9(this, obj);
            case 10:
                return apply$10(this, obj);
            case 11:
                return apply$11(this, obj);
            case 12:
                return apply$12(this, obj);
            case 13:
                return apply$13(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS478S0100000_47(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final Object apply$11(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        ((LayoutTaskV2) aFunctionS478S0100000_47.l0).LIZJ((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object apply$9(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        IDragonPage iDragonPage = (IDragonPage) obj;
        ((DefaultFrameController) aFunctionS478S0100000_47.l0).getClient().c.onLoadChapterDataEnd(iDragonPage);
        return iDragonPage;
    }

    public AFunctionS478S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object apply$6(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        T t2;
        DataResult dataResult = (DataResult) obj;
        IDragonPage iDragonPage = (IDragonPage) aFunctionS478S0100000_47.l0;
        if ((iDragonPage instanceof InterceptPageData) && (t2 = dataResult.data) != 0 && dataResult.throwable != null) {
            ((InterceptPageData) iDragonPage).LIZLLL((IDragonPage) t2);
        }
        return Unit.INSTANCE;
    }

    public static final Object apply$7(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        T t2;
        DataResult dataResult = (DataResult) obj;
        IDragonPage iDragonPage = (IDragonPage) aFunctionS478S0100000_47.l0;
        if ((iDragonPage instanceof InterceptPageData) && (t2 = dataResult.data) != 0 && dataResult.throwable != null) {
            ((InterceptPageData) iDragonPage).LIZJ((IDragonPage) t2);
        }
        return Unit.INSTANCE;
    }

    public static final Object apply$8(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        T t2;
        DataResult dataResult = (DataResult) obj;
        IDragonPage iDragonPage = ((C2216091Bhc) aFunctionS478S0100000_47.l0).b;
        if ((iDragonPage instanceof InterceptPageData) && (t2 = dataResult.data) != 0 && dataResult.throwable != null) {
            ((InterceptPageData) iDragonPage).LIZJ((IDragonPage) t2);
        }
        return Unit.INSTANCE;
    }

    public static final Object apply$5(AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) {
        LogHelper logHelper = ((DefaultFrameController) aFunctionS478S0100000_47.l0).getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预加载数据异常， error = ");
        sb.append(Log.getStackTraceString((Throwable) obj));
        logHelper.error(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object apply$10(final AFunctionS478S0100000_47 aFunctionS478S0100000_47, Object obj) throws ReaderException {
        ContentParserArgs contentParserArgs = (ContentParserArgs) obj;
        LayoutTaskV2 layoutTaskV2 = (LayoutTaskV2) aFunctionS478S0100000_47.l0;
        if (layoutTaskV2.LJIILIIL) {
            final AtomicReference atomicReference = new AtomicReference(null);
            ((LayoutTaskV2) aFunctionS478S0100000_47.l0).LJIIL.LJI(new StreamContentParserArgs(contentParserArgs, new StreamParseCallback() { // from class: X.1Bib
                @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
                public final boolean LIZIZ() {
                    if (((LayoutTaskV2) this.LIZ.l0).LIZJ.get() == LayoutTaskV2.EmitterState.Terminated || ((LayoutTaskV2) this.LIZ.l0).LIZLLL.get() == LayoutTaskV2.State.Terminated) {
                        return true;
                    }
                    return false;
                }

                @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
                public final boolean LIZ(IDragonPage iDragonPage) {
                    boolean zIsRedirectTargetPage = ((LayoutTaskV2) this.LIZ.l0).LJIIJJI.isRedirectTargetPage(iDragonPage);
                    if (zIsRedirectTargetPage) {
                        AtomicReference atomicReference2 = atomicReference;
                        while (!atomicReference2.compareAndSet(null, iDragonPage) && atomicReference2.get() == null) {
                        }
                    }
                    return zIsRedirectTargetPage;
                }

                @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
                public final void onPageParsed(List<? extends IDragonPage> list) {
                    IDragonPage iDragonPage = (IDragonPage) atomicReference.get();
                    if (iDragonPage != null) {
                        ((LayoutTaskV2) this.LIZ.l0).LIZLLL(iDragonPage);
                    }
                }

                @Override // com.dragon.reader.lib.parserlevel.StreamParseCallback
                public final void onParseFinished(StreamParseResult streamParseResult) {
                    if (((LayoutTaskV2) this.LIZ.l0).LIZJ.get() == LayoutTaskV2.EmitterState.Initial) {
                        LayoutTaskV2 layoutTaskV22 = (LayoutTaskV2) this.LIZ.l0;
                        layoutTaskV22.LIZLLL(layoutTaskV22.LJ(layoutTaskV22.LJIIJJI, layoutTaskV22.LJIIIIZZ, streamParseResult.LIZ));
                    }
                    ((LayoutTaskV2) this.LIZ.l0).LIZIZ();
                }
            }));
            if (((LayoutTaskV2) aFunctionS478S0100000_47.l0).LIZJ.get() != LayoutTaskV2.EmitterState.Terminated) {
                LayoutTaskV2 layoutTaskV22 = (LayoutTaskV2) aFunctionS478S0100000_47.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stream layout not terminated, chapterId = ");
                sb.append(((LayoutTaskV2) aFunctionS478S0100000_47.l0).LIZIZ);
                layoutTaskV22.LIZJ(new ReaderException(-7, StringBuilderCache.release(sb)));
            }
        } else {
            List<IDragonPage> listLJFF = layoutTaskV2.LJIIL.LJFF(contentParserArgs);
            if (!listLJFF.isEmpty()) {
                LayoutTaskV2 layoutTaskV23 = (LayoutTaskV2) aFunctionS478S0100000_47.l0;
                layoutTaskV23.LIZLLL(layoutTaskV23.LJ(layoutTaskV23.LJIIJJI, layoutTaskV23.LJIIIIZZ, listLJFF));
                ((LayoutTaskV2) aFunctionS478S0100000_47.l0).LIZIZ();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fail to parse content data ,chapterId = ");
                sb2.append(((LayoutTaskV2) aFunctionS478S0100000_47.l0).LIZIZ);
                throw new ReaderException(-6, StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }
}

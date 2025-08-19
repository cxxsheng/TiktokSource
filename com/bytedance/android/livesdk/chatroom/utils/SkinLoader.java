package com.bytedance.android.livesdk.chatroom.utils;

import X.C07B8;
import X.C07BE;
import X.C07BF;
import X.C07BH;
import X.C21248617yr;
import X.InterfaceC1889007Lh;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader$loopLoadImg$2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SkinLoader {
    public static final ArrayList<InterfaceC1889007Lh> LIZIZ = new ArrayList<>();
    public final Map<String, C07BE> LIZ;

    public SkinLoader(Map<String, C07BE> map) {
        this.LIZ = map;
    }

    public static C07BF LIZ(C07BE c07be) {
        final Object obj;
        if (c07be != null) {
            obj = c07be.LIZ;
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            if (obj == null) {
                obj = "";
            }
            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(obj));
            return new RemoteUrlImgHandler(iImageModel);
        }
        if (obj instanceof IImageModel) {
            return new RemoteUrlImgHandler((IImageModel) obj);
        }
        if (obj instanceof Integer) {
            return new C07BF(obj) { // from class: X.07BG
                public final Object LIZ;

                @Override // X.C07BF
                public final Observable<Drawable> LIZIZ() {
                    Drawable drawableLIZJ = LIZJ();
                    if (drawableLIZJ == null) {
                        return null;
                    }
                    return Observable.just(drawableLIZJ);
                }

                public final Drawable LIZJ() {
                    Object objCreateFailure;
                    Object obj2 = this.LIZ;
                    Object obj3 = null;
                    if (obj2 instanceof Integer) {
                        try {
                            objCreateFailure = C1621630sBy.LJIIJJI(((Number) obj2).intValue());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.loc78", "gdra1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj3 = objCreateFailure;
                        }
                        return (Drawable) obj3;
                    }
                    if (!(obj2 instanceof Drawable)) {
                        return null;
                    }
                    return (Drawable) obj2;
                }

                {
                    this.LIZ = obj;
                }

                @Override // X.C07BF
                public final Disposable LIZ(SkinLoader$loopLoadImg$2 skinLoader$loopLoadImg$2, View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Drawable drawableLIZJ = LIZJ();
                    if (drawableLIZJ != null) {
                        skinLoader$loopLoadImg$2.LIZIZ(SkinLoadResultType.SUCCESS, "");
                        view.setBackgroundDrawable(drawableLIZJ);
                        return null;
                    }
                    skinLoader$loopLoadImg$2.LIZIZ(SkinLoadResultType.ERROR, "drawable is null");
                    return null;
                }
            };
        }
        if (!(obj instanceof Drawable)) {
            return null;
        }
        return new C07BF(obj) { // from class: X.07BG
            public final Object LIZ;

            @Override // X.C07BF
            public final Observable<Drawable> LIZIZ() {
                Drawable drawableLIZJ = LIZJ();
                if (drawableLIZJ == null) {
                    return null;
                }
                return Observable.just(drawableLIZJ);
            }

            public final Drawable LIZJ() {
                Object objCreateFailure;
                Object obj2 = this.LIZ;
                Object obj3 = null;
                if (obj2 instanceof Integer) {
                    try {
                        objCreateFailure = C1621630sBy.LJIIJJI(((Number) obj2).intValue());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.loc78", "gdra1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj3 = objCreateFailure;
                    }
                    return (Drawable) obj3;
                }
                if (!(obj2 instanceof Drawable)) {
                    return null;
                }
                return (Drawable) obj2;
            }

            {
                this.LIZ = obj;
            }

            @Override // X.C07BF
            public final Disposable LIZ(SkinLoader$loopLoadImg$2 skinLoader$loopLoadImg$2, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Drawable drawableLIZJ = LIZJ();
                if (drawableLIZJ != null) {
                    skinLoader$loopLoadImg$2.LIZIZ(SkinLoadResultType.SUCCESS, "");
                    view.setBackgroundDrawable(drawableLIZJ);
                    return null;
                }
                skinLoader$loopLoadImg$2.LIZIZ(SkinLoadResultType.ERROR, "drawable is null");
                return null;
            }
        };
    }

    public final String LIZIZ(C07B8 resKey) {
        Object obj;
        C07BE c07be;
        Intrinsics.checkNotNullParameter(resKey, "resKey");
        Map<String, C07BE> map = this.LIZ;
        if (map == null || (c07be = map.get(resKey.LIZ.getKey())) == null || (obj = c07be.LIZ) == null) {
            C07BE c07be2 = resKey.LIZIZ;
            if (c07be2 != null) {
                obj = c07be2.LIZ;
            } else {
                obj = null;
            }
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof IImageModel)) {
            return null;
        }
        List<String> urls = ((IImageModel) obj).getUrls();
        Intrinsics.checkNotNullExpressionValue(urls, "<get-urls>(...)");
        return (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0);
    }

    public final void LIZJ(C07B8 key, View view, C07BH c07bh) {
        C07BE c07be;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getVisibility() != 0) {
            c07bh.LIZIZ(SkinLoadResultType.ERROR, "warn:view is invisible");
        }
        ArrayList<C07BE> arrayList = new ArrayList<>();
        Map<String, C07BE> map = this.LIZ;
        if (map != null && (c07be = map.get(key.LIZ.getKey())) != null) {
            arrayList.add(c07be);
        }
        C07BE c07be2 = key.LIZIZ;
        if (c07be2 != null) {
            arrayList.add(c07be2);
        }
        LIZLLL(arrayList, 0, view, c07bh);
    }

    public final void LIZLLL(ArrayList<C07BE> arrayList, int i, View view, C07BH c07bh) {
        if (i >= arrayList.size()) {
            if (c07bh != null) {
                c07bh.LIZIZ(SkinLoadResultType.ERROR, "all_data_failed");
                return;
            }
            return;
        }
        C07BF c07bfLIZ = LIZ(arrayList.get(i));
        AFLambdaS299S0000000_3 actionWhenNull = AFLambdaS299S0000000_3.get$arr$(188);
        Intrinsics.checkNotNullParameter(actionWhenNull, "actionWhenNull");
        if (c07bfLIZ == null) {
            actionWhenNull.invoke();
            return;
        }
        Disposable disposableLIZ = c07bfLIZ.LIZ(new SkinLoader$loopLoadImg$2(c07bh, i, this, arrayList, view), view);
        if (disposableLIZ == null || c07bh == null) {
            return;
        }
        c07bh.LIZ(disposableLIZ);
    }
}

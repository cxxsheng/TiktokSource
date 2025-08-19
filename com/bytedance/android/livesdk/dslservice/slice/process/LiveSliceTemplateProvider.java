package com.bytedance.android.livesdk.dslservice.slice.process;

import X.C2323661Fqj;
import X.C2323741Fqr;
import X.C2323751Fqs;
import X.C2323781Fqv;
import X.C2323791Fqw;
import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.livesdk.dslservice.gecko.GeckoUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveSliceTemplateProvider implements ISlcTemplateProvider {
    public final C2323781Fqv LIZ;

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
    public final void release() {
    }

    public LiveSliceTemplateProvider() {
        C2323781Fqv cacheManager = C2323781Fqv.LIZ;
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        this.LIZ = cacheManager;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
    public final void loadTemplate(SlcCreateViewInfo createViewInfo, Map<String, ? extends Object> map, final ISlcTemplateCreateListener listener) {
        C2323741Fqr c2323741Fqr;
        final C2323751Fqs c2323751Fqs;
        SlcTemplateViewInfo slcTemplateViewInfoPoll;
        Context context;
        View view;
        Intrinsics.checkNotNullParameter(createViewInfo, "createViewInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context context2 = null;
        if (createViewInfo instanceof C2323741Fqr) {
            c2323741Fqr = (C2323741Fqr) createViewInfo;
        } else {
            c2323741Fqr = null;
        }
        String name = createViewInfo.getName();
        String url = createViewInfo.getUrl();
        if (c2323741Fqr != null && (c2323751Fqs = c2323741Fqr.LIZ) != null) {
            String str = c2323741Fqr.LIZIZ;
            this.LIZ.getClass();
            SlcElement slcElementLIZ = C2323781Fqv.LIZIZ.LIZ(c2323751Fqs);
            this.LIZ.getClass();
            C2323791Fqw c2323791Fqw = C2323781Fqv.LIZJ;
            c2323791Fqw.getClass();
            LinkedList<SlcTemplateViewInfo> linkedListLIZ = c2323791Fqw.LIZ(c2323751Fqs);
            if (linkedListLIZ != null) {
                slcTemplateViewInfoPoll = linkedListLIZ.poll();
            } else {
                slcTemplateViewInfoPoll = null;
            }
            WeakReference<Context> weakReference = c2323741Fqr.LIZJ;
            if (weakReference != null) {
                context = weakReference.get();
            } else {
                context = null;
            }
            if (slcTemplateViewInfoPoll != null && (view = slcTemplateViewInfoPoll.getView()) != null) {
                context2 = view.getContext();
            }
            boolean zAreEqual = Intrinsics.areEqual(context, context2);
            if (slcTemplateViewInfoPoll != null && zAreEqual) {
                C2323661Fqj.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(name, 18));
                listener.notifyTemplateCreate(new SlcTemplateCreateResult(slcTemplateViewInfoPoll, slcElementLIZ, true, "ViewCache", 440));
            } else {
                if (slcElementLIZ != null) {
                    LIZIZ(name, listener, slcElementLIZ, false);
                    return;
                }
                if (str != null && str.length() > 0) {
                    C2323661Fqj.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(name, 19));
                    LIZ(str, c2323751Fqs, "LocalRawData", listener);
                } else {
                    C2323661Fqj.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(name, 20));
                    GeckoUtils.LIZ(C2323661Fqj.LJ, name, url, new Function3<File, Boolean, String, Unit>() { // from class: com.bytedance.android.livesdk.dslservice.slice.process.LiveSliceTemplateProvider.loadTemplate.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(File file, Boolean bool, String str2) {
                            SlcElement slcElementLIZ2;
                            File file2 = file;
                            bool.booleanValue();
                            String loadFrom = str2;
                            Intrinsics.checkNotNullParameter(file2, "file");
                            Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
                            LiveSliceTemplateProvider liveSliceTemplateProvider = LiveSliceTemplateProvider.this;
                            C2323751Fqs c2323751Fqs2 = c2323751Fqs;
                            ISlcTemplateCreateListener iSlcTemplateCreateListener = listener;
                            liveSliceTemplateProvider.LIZ.getClass();
                            if (c2323751Fqs2 == null) {
                                slcElementLIZ2 = null;
                            } else {
                                slcElementLIZ2 = C2323781Fqv.LIZIZ.LIZ(c2323751Fqs2);
                            }
                            if (slcElementLIZ2 != null) {
                                LiveSliceTemplateProvider.LIZIZ(c2323751Fqs2.LIZ, iSlcTemplateCreateListener, slcElementLIZ2, true);
                            } else {
                                LiveSliceTemplateProvider.this.LIZ(FilesKt__FileReadWriteKt.readText$default(file2, null, 1, null), c2323751Fqs, loadFrom, listener);
                            }
                            return Unit.INSTANCE;
                        }
                    }, AFLambdaS383S0000000_25.get$arr$(115));
                }
            }
        }
    }

    public static void LIZIZ(String str, ISlcTemplateCreateListener iSlcTemplateCreateListener, SlcElement slcElement, boolean z) {
        String str2;
        C2323661Fqj.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str, 17));
        if (z) {
            str2 = "RemoteData";
        } else {
            str2 = "NodeCache";
        }
        iSlcTemplateCreateListener.notifyTemplateCreate(new SlcTemplateCreateResult(null, slcElement, false, str2, 441));
    }

    public final void LIZ(String str, C2323751Fqs key, String str2, ISlcTemplateCreateListener iSlcTemplateCreateListener) {
        SlcElement slcElement;
        GsonUtil.LIZ.getClass();
        Object objLIZ = GsonUtil.LIZ(str, ISlcElement.class);
        if (objLIZ instanceof SlcElement) {
            slcElement = (SlcElement) objLIZ;
        } else {
            slcElement = null;
        }
        this.LIZ.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (slcElement != null && (key.LIZIZ.length() != 0 || key.LIZJ.length() != 0)) {
            C2323781Fqv.LIZIZ.LIZIZ().put(key, slcElement);
        }
        iSlcTemplateCreateListener.notifyTemplateCreate(new SlcTemplateCreateResult(null, slcElement, false, str2, 441));
    }
}

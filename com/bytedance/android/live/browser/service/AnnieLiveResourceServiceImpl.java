package com.bytedance.android.live.browser.service;

import X.C1457290nuu;
import X.C1482060oYr;
import X.InterfaceC1429040nBL;
import X.InterfaceC1457310nuw;
import X.InterfaceC1537190pzm;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class AnnieLiveResourceServiceImpl implements InterfaceC1537190pzm {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AnnieLiveResourceServiceImpl$mChannels$2) new Function0<List<String>>() { // from class: com.bytedance.android.live.browser.service.AnnieLiveResourceServiceImpl$mChannels$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            ArrayList arrayList = new ArrayList();
            List<String> DOUYIN_CHANNEL_LIST = C1482060oYr.LIZ;
            Intrinsics.checkNotNullExpressionValue(DOUYIN_CHANNEL_LIST, "DOUYIN_CHANNEL_LIST");
            arrayList.addAll(DOUYIN_CHANNEL_LIST);
            List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.02jO
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            arrayList.addAll(value);
            return arrayList;
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(264));

    @Override // X.InterfaceC1537190pzm
    public final List<String> LJIIZILJ() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1537190pzm
    public final WebResourceResponse loadResource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C1457290nuu c1457290nuu = C1457290nuu.LIZIZ;
        c1457290nuu.getClass();
        Uri uri = Uri.parse(url);
        Iterator<InterfaceC1457310nuw> it = c1457290nuu.LIZ.iterator();
        while (it.hasNext()) {
            WebResourceResponse webResourceResponseLIZ = it.next().LIZ(uri);
            if (webResourceResponseLIZ != null) {
                return webResourceResponseLIZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1537190pzm
    public final String LJJIJIIJI(final String str) {
        boolean z;
        char c;
        Object next;
        boolean z2;
        boolean z3;
        Object objCreateFailure;
        String strRelease;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String strSubstring = null;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "data:image", false, 2, null)) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "app://", false, 2, null)) {
                    String strSubstring2 = str.substring(6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("res:///");
                    sb.append(strSubstring2);
                    return StringBuilderCache.release(sb);
                }
                if (new SSettingKey<Boolean>() { // from class: X.0Olg
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    Pair pair = (Pair) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence((List) this.LIZ.getValue()), new Function1<String, Pair<? extends String, ? extends Integer>>() { // from class: com.bytedance.android.live.browser.service.AnnieLiveResourceServiceImpl$getRedirectImgUrl$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Integer> invoke(String str2) {
                            String ch = str2;
                            Intrinsics.checkNotNullParameter(ch, "ch");
                            Integer numValueOf = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) str, ch, 0, false, 6, (Object) null));
                            if (numValueOf.intValue() <= -1 && 0 == 0) {
                                return null;
                            }
                            return new Pair<>(ch, Integer.valueOf(numValueOf.intValue()));
                        }
                    }));
                    if (pair != null) {
                        String str2 = (String) pair.getFirst();
                        String strSubstring3 = str.substring(((Number) pair.getSecond()).intValue() + str2.length() + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append('/');
                        sb2.append(strSubstring3);
                        if (liveResourcesDistribution.fileExists(StringBuilderCache.release(sb2))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).N2());
                            sb3.append('/');
                            sb3.append(liveResourcesDistribution.getWebcastAccessKey());
                            sb3.append('/');
                            sb3.append(str2);
                            sb3.append('/');
                            sb3.append(liveResourcesDistribution.getChannelVersion(str2));
                            sb3.append("/res/");
                            sb3.append(strSubstring3);
                            String strRelease2 = StringBuilderCache.release(sb3);
                            try {
                                if (new File(strRelease2).exists()) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("file://");
                                    sb4.append(strRelease2);
                                    return StringBuilderCache.release(sb4);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.se.ann17", "gred1imgur", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        try {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).o());
                            sb5.append('/');
                            sb5.append(strSubstring3);
                            strRelease = StringBuilderCache.release(sb5);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.se.ann17", "gred1imgur", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (new File(strRelease).exists()) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("file://");
                            sb6.append(strRelease);
                            return StringBuilderCache.release(sb6);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1865boximpl(objCreateFailure);
                        return "";
                    }
                    return "";
                }
                if (!TextUtils.isEmpty(str) && LiveResourcesDistribution.INSTANCE.interceptRequest(null, str) != null) {
                    Iterator it = ((List) this.LIZ.getValue()).iterator();
                    int iIndexOf$default = -1;
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str3 = (String) next;
                            if (str != null) {
                                c = '/';
                                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str3, 0, false, 6, (Object) null);
                            } else {
                                c = '/';
                                iIndexOf$default = -1;
                            }
                            if (iIndexOf$default > 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                break;
                            }
                        } else {
                            c = '/';
                            next = null;
                            break;
                        }
                    }
                    String str4 = (String) next;
                    if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("file://");
                        sb7.append(((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).o());
                        sb7.append(c);
                        if (str != null) {
                            strSubstring = str.substring(iIndexOf$default + str4.length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        sb7.append(strSubstring);
                        String strRelease3 = StringBuilderCache.release(sb7);
                        try {
                            if (new File(URI.create(strRelease3)).exists()) {
                                return strRelease3;
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return "";
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.a.l.bro1.se.ann17", "gred1imgur", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th3));
                            return "";
                        }
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
        return "";
    }
}

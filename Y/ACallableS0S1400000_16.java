package Y;

import X.C0GU1;
import X.C0RTX;
import X.C2268221DjV;
import X.InterfaceC679930Qey;
import android.os.Bundle;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.types.mimoji.PersonalEffectUpdateHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public class ACallableS0S1400000_16 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1400000_16 aCallableS0S1400000_16) throws Throwable {
        JsonReader jsonReader;
        Throwable th;
        Map map = (Map) aCallableS0S1400000_16.l1;
        final String str = aCallableS0S1400000_16.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS0S1400000_16.l2;
        final InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aCallableS0S1400000_16.l3;
        C0GU1 c0gu1 = (C0GU1) aCallableS0S1400000_16.l4;
        List list = (List) map.get(str);
        final ArrayList arrayList = new ArrayList();
        if (!Lists.isEmpty(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    jsonReader = new JsonReader(new InputStreamReader(new FileInputStream((String) it.next())));
                    try {
                        Effect effect = (Effect) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(jsonReader, Effect.class);
                        if (effect != null) {
                            StickerWrapper stickerWrapper = new StickerWrapper(null, 3, effect);
                            stickerWrapper.c = 1;
                            arrayList.add(stickerWrapper);
                        }
                    } catch (Exception e) {
                        e = e;
                        try {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.avt", "lolocef", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (jsonReader != null) {
                                jsonReader.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (jsonReader == null) {
                                throw th;
                            }
                            try {
                                jsonReader.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.uti.avt", "lolocef", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jsonReader.close();
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    jsonReader = null;
                } catch (Throwable th4) {
                    throw th4;
                }
                try {
                    jsonReader.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.uti.avt", "lolocef", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
        }
        if (arrayList.isEmpty()) {
            taskCompletionSource.trySetResult(new Bundle());
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
        } else {
            C0RTX c0rtx = new C0RTX() { // from class: X.0RTm
                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZIZ(ExceptionResult exceptionResult) {
                    InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                    taskCompletionSource.LIZLLL(exceptionResult.getException());
                }

                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZJ(ResourceListModel resourceListModel, List list2) {
                    InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                    if (Lists.isEmpty(list2)) {
                        taskCompletionSource.trySetResult(new Bundle());
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("update_effect_id", str);
                    bundle.putParcelableArrayList("update_effect_extra", new ArrayList<>(list2));
                    taskCompletionSource.trySetResult(bundle);
                }

                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZ(String str2, Effect effect2, ResourceListModel resourceListModel) {
                    PersonalEffectUpdateHelper.LIZ.LIZIZ(str, effect2, arrayList, 0, resourceListModel, this);
                }

                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZLLL(String str2, List<StickerWrapper> list2, StickerWrapper stickerWrapper2, Exception exc) {
                    InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                    if (Lists.isEmpty(list2)) {
                        taskCompletionSource.trySetResult(new Bundle());
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("update_effect_id", str);
                    bundle.putParcelableArrayList("update_effect_extra", new ArrayList<>(list2));
                    taskCompletionSource.trySetResult(bundle);
                }
            };
            PersonalEffectUpdateHelper.LIZ.reset();
            for (int i = 0; i < arrayList.size(); i++) {
                PersonalEffectUpdateHelper.LIZ.LIZ(c0gu1, str, (StickerWrapper) arrayList.get(i), i, arrayList, c0rtx);
            }
        }
        return null;
    }

    public static final Object call$1(ACallableS0S1400000_16 aCallableS0S1400000_16) throws Throwable {
        JsonReader jsonReader;
        Throwable th;
        Map map = (Map) aCallableS0S1400000_16.l1;
        final String str = aCallableS0S1400000_16.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS0S1400000_16.l2;
        final InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aCallableS0S1400000_16.l3;
        C0GU1 c0gu1 = (C0GU1) aCallableS0S1400000_16.l4;
        List list = (List) map.get(str);
        final ArrayList arrayList = new ArrayList();
        if (!Lists.isEmpty(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    jsonReader = new JsonReader(new InputStreamReader(new FileInputStream((String) it.next())));
                    try {
                        Effect effect = (Effect) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(jsonReader, Effect.class);
                        if (effect != null) {
                            StickerWrapper stickerWrapper = new StickerWrapper(null, 3, effect);
                            stickerWrapper.c = 1;
                            arrayList.add(stickerWrapper);
                        }
                    } catch (Exception e) {
                        e = e;
                        try {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.sca3", "lolocef", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (jsonReader != null) {
                                jsonReader.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (jsonReader == null) {
                                throw th;
                            }
                            try {
                                jsonReader.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.uti.sca3", "lolocef", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jsonReader.close();
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    jsonReader = null;
                } catch (Throwable th4) {
                    throw th4;
                }
                try {
                    jsonReader.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.uti.sca3", "lolocef", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
        }
        if (arrayList.isEmpty()) {
            taskCompletionSource.trySetResult(new Bundle());
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
        } else {
            C0RTX c0rtx = new C0RTX() { // from class: X.0RTn
                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZIZ(ExceptionResult exceptionResult) {
                    InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                    taskCompletionSource.LIZLLL(exceptionResult.getException());
                }

                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZJ(ResourceListModel resourceListModel, List list2) {
                    InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                    if (Lists.isEmpty(list2)) {
                        taskCompletionSource.trySetResult(new Bundle());
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("update_effect_id", str);
                    bundle.putParcelableArrayList("update_effect_extra", new ArrayList<>(list2));
                    taskCompletionSource.trySetResult(bundle);
                }

                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZ(String str2, Effect effect2, ResourceListModel resourceListModel) {
                    PersonalEffectUpdateHelper.LIZ.LIZIZ(str, effect2, arrayList, 0, resourceListModel, this);
                }

                @Override // X.C0RTX, X.InterfaceC700620RTl
                public final void LIZLLL(String str2, List<StickerWrapper> list2, StickerWrapper stickerWrapper2, Exception exc) {
                    InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                    if (Lists.isEmpty(list2)) {
                        taskCompletionSource.trySetResult(new Bundle());
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("update_effect_id", str);
                    bundle.putParcelableArrayList("update_effect_extra", new ArrayList<>(list2));
                    taskCompletionSource.trySetResult(bundle);
                }
            };
            PersonalEffectUpdateHelper.LIZ.reset();
            for (int i = 0; i < arrayList.size(); i++) {
                PersonalEffectUpdateHelper.LIZ.LIZ(c0gu1, str, (StickerWrapper) arrayList.get(i), i, arrayList, c0rtx);
            }
        }
        return null;
    }

    public ACallableS0S1400000_16(Map map, String str, TaskCompletionSource taskCompletionSource, InterfaceC679930Qey interfaceC679930Qey, C0GU1 c0gu1, int i) {
        this.$t = i;
        this.l1 = map;
        this.s0 = str;
        this.l2 = taskCompletionSource;
        this.l3 = interfaceC679930Qey;
        this.l4 = c0gu1;
    }
}

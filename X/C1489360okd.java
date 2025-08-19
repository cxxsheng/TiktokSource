package X;

import android.util.Pair;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0okd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489360okd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final String str2, final Function2 function2) {
        GeckoClient geckoClientLIZ = C1489320okZ.LIZ(str);
        if (geckoClientLIZ != null) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            CheckRequestBodyModel.TargetChannel targetChannel = new CheckRequestBodyModel.TargetChannel();
            targetChannel.channelName = str2;
            arrayList.add(targetChannel);
            if (str != null) {
                map.put(str, arrayList);
                if (function2 != null) {
                    geckoClientLIZ.checkUpdateMulti(map, new GeckoUpdateListener(str, str2, function2) { // from class: X.02IG
                        public final String LIZ;
                        public final String LIZIZ;
                        public final Function2<Boolean, String, Unit> LIZJ;

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                            super.onLocalNewestVersion(localPackageModel);
                            this.LIZJ.invoke(Boolean.TRUE, null);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                            String message;
                            Function2<Boolean, String, Unit> function22 = this.LIZJ;
                            Boolean bool = Boolean.FALSE;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            function22.invoke(bool, message);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                            String message;
                            Function2<Boolean, String, Unit> function22 = this.LIZJ;
                            Boolean bool = Boolean.FALSE;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            function22.invoke(bool, message);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                            String message;
                            Function2<Boolean, String, Unit> function22 = this.LIZJ;
                            Boolean bool = Boolean.FALSE;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            function22.invoke(bool, message);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFailed(String str3, Throwable th) {
                            String message;
                            Function2<Boolean, String, Unit> function22 = this.LIZJ;
                            Boolean bool = Boolean.FALSE;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            function22.invoke(bool, message);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(String channel, long j) {
                            Intrinsics.checkNotNullParameter(channel, "channel");
                            this.LIZJ.invoke(Boolean.TRUE, null);
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map2, Map<String, List<UpdatePackage>> map3) {
                            List<UpdatePackage> list;
                            List<Pair<String, Long>> list2;
                            if (this.LIZIZ != null) {
                                if (map2 != null && (list2 = map2.get(this.LIZ)) != null) {
                                    Iterator<T> it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (Intrinsics.areEqual(((Pair) next).first, this.LIZIZ)) {
                                            if (next != null) {
                                                return;
                                            }
                                        }
                                    }
                                }
                                if (map3 != null && (list = map3.get(this.LIZ)) != null) {
                                    Iterator<T> it2 = list.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it2.next();
                                        if (Intrinsics.areEqual(((UpdatePackage) next2).getChannel(), this.LIZIZ)) {
                                            if (next2 != null) {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            this.LIZJ.invoke(Boolean.FALSE, "check server version error");
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                            String message;
                            Function2<Boolean, String, Unit> function22 = this.LIZJ;
                            Boolean bool = Boolean.FALSE;
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            function22.invoke(bool, message);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(str, "ak");
                            Intrinsics.checkNotNullParameter(function2, "listener");
                            this.LIZ = str;
                            this.LIZIZ = str2;
                            this.LIZJ = function2;
                        }
                    });
                }
            }
        }
    }
}

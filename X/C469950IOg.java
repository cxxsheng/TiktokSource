package X;

import android.content.Context;
import com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: X.0IOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469950IOg {
    public final ArrayList<String> LIZ = new ArrayList<>();
    public InterfaceC469960IOh LIZIZ = null;
    public final Context LIZJ;
    public final WeakReference<C0IOS> LIZLLL;
    public final /* synthetic */ C0IOS LJ;

    public final void LIZJ() {
        String string;
        ArrayList<String> arrayList = this.LIZ;
        if (arrayList != null) {
            StringBuilder sb = new StringBuilder(arrayList.size());
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append(arrayList.get(i));
                if (i < arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            string = sb.toString();
        } else {
            string = null;
        }
        this.LIZIZ.putString("data_index", string);
    }

    public final boolean LIZ() {
        InterfaceC469960IOh interfaceC469960IOh;
        if (this.LIZIZ == null) {
            C0IOY c0ioy = this.LJ.LJJ;
            if (c0ioy != null) {
                C470000IOl c470000IOl = (C470000IOl) c0ioy;
                IKVStorageProvider iKVStorageProvider = c470000IOl.LIZ;
                if (iKVStorageProvider != null && iKVStorageProvider.getKVStorage("TTVideoEngine_vod_strategy_database_v01", "repo_kv_for_vod") != null) {
                    final InterfaceC470030IOo kVStorage = c470000IOl.LIZ.getKVStorage("TTVideoEngine_vod_strategy_database_v01", "repo_kv_for_vod");
                    interfaceC469960IOh = new InterfaceC469960IOh(kVStorage) { // from class: X.0IOk
                        public final InterfaceC470030IOo LIZ;

                        @Override // X.InterfaceC469960IOh
                        public final boolean clear() {
                            InterfaceC470030IOo interfaceC470030IOo = this.LIZ;
                            if (interfaceC470030IOo == null) {
                                return false;
                            }
                            return interfaceC470030IOo.clear();
                        }

                        {
                            this.LIZ = kVStorage;
                        }

                        @Override // X.InterfaceC469960IOh
                        public final String getString(String str) {
                            InterfaceC470030IOo interfaceC470030IOo = this.LIZ;
                            if (interfaceC470030IOo == null) {
                                return "";
                            }
                            return interfaceC470030IOo.getString(str);
                        }

                        @Override // X.InterfaceC469960IOh
                        public final boolean removeString(String str) {
                            InterfaceC470030IOo interfaceC470030IOo = this.LIZ;
                            if (interfaceC470030IOo == null) {
                                return false;
                            }
                            interfaceC470030IOo.removeString(str);
                            return false;
                        }

                        @Override // X.InterfaceC469960IOh
                        public final boolean putString(String str, String str2) {
                            InterfaceC470030IOo interfaceC470030IOo = this.LIZ;
                            if (interfaceC470030IOo == null) {
                                return false;
                            }
                            return interfaceC470030IOo.putString(str, str2);
                        }
                    };
                } else {
                    interfaceC469960IOh = new InterfaceC469960IOh() { // from class: X.0IOj
                        @Override // X.InterfaceC469960IOh
                        public final boolean clear() {
                            return true;
                        }

                        @Override // X.InterfaceC469960IOh
                        public final String getString(String str) {
                            return "";
                        }

                        @Override // X.InterfaceC469960IOh
                        public final boolean putString(String str, String str2) {
                            return true;
                        }

                        @Override // X.InterfaceC469960IOh
                        public final boolean removeString(String str) {
                            return true;
                        }
                    };
                }
                this.LIZIZ = interfaceC469960IOh;
                TTVideoEngineLog.d("VCStrategy", "use kv storage provider");
            } else {
                this.LIZIZ = new C438960H3b(this.LIZJ, "TTVideoEngine_vod_strategy_database_v01");
                TTVideoEngineLog.d("VCStrategy", "use KVDBManager");
                return ((C438960H3b) this.LIZIZ).LIZLLL;
            }
        }
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r8 = this;
            java.lang.ref.WeakReference<X.0IOS> r0 = r8.LIZLLL
            java.lang.Object r4 = r0.get()
            X.0IOS r4 = (X.C0IOS) r4
            if (r4 != 0) goto Lb
            return
        Lb:
            X.0IOh r1 = r8.LIZIZ
            java.lang.String r0 = "data_index"
            java.lang.String r1 = r1.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 0
            if (r0 != 0) goto L83
            java.lang.String r0 = ","
            java.lang.String[] r5 = r1.split(r0)     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L83
            int r0 = r5.length     // Catch: java.lang.Throwable -> L3c
            if (r0 <= 0) goto L83
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3c
            r6.<init>()     // Catch: java.lang.Throwable -> L3c
            int r3 = r5.length     // Catch: java.lang.Throwable -> L3e
            r2 = 0
        L2c:
            if (r2 >= r3) goto L51
            r1 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto L39
            r6.add(r1)     // Catch: java.lang.Throwable -> L3e
        L39:
            int r2 = r2 + 1
            goto L2c
        L3c:
            r5 = move-exception
            goto L40
        L3e:
            r5 = move-exception
            r7 = r6
        L40:
            java.lang.String r3 = "c.s.tt.str1.str5"
            java.lang.String r2 = "strtstrar"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r5)
            if (r7 == 0) goto L83
            goto L52
        L51:
            r7 = r6
        L52:
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L83
            java.util.ArrayList<java.lang.String> r0 = r8.LIZ
            r0.addAll(r7)
            java.util.Iterator r3 = r7.iterator()
        L61:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            X.0IOh r0 = r8.LIZIZ
            java.lang.String r2 = r0.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L61
            com.bytedance.vcloud.strategy.StrategyCenter r1 = r4.LJIIIZ()
            r0 = 31210(0x79ea, float:4.3735E-41)
            r1.businessEvent(r0, r2)
            goto L61
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C469950IOg.LIZIZ():void");
    }

    public C469950IOg(C0IOS c0ios, Context context, C0IOS c0ios2) {
        this.LJ = c0ios;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LIZJ = context;
        this.LIZLLL = new WeakReference<>(c0ios2);
    }
}

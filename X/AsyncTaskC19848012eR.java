package X;

import Y.AConsumerS109S0100000_22;
import com.bytedance.android.livesdk.utils.FileUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12eR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class AsyncTaskC19848012eR extends PthreadAsyncTask<Object, Object, Integer> {
    public final Task h;
    public final Map<String, String> i;
    public final boolean j;
    public final boolean k;
    public InterfaceC19848412eV l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C19848212eT f4009m;

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        super.onCancelled(obj);
        Task task = this.h;
        if (task != null) {
            ((ConcurrentHashMap) this.f4009m.LIZ).remove(task);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Integer num = (Integer) obj;
        Task task = this.h;
        if (task != null) {
            ((ConcurrentHashMap) this.f4009m.LIZ).remove(task);
            if (this.l != null) {
                if (num.intValue() == 0) {
                    InterfaceC19848412eV interfaceC19848412eV = this.l;
                    String str = this.h.path;
                    C19848312eU c19848312eU = (C19848312eU) interfaceC19848412eV;
                    c19848312eU.getClass();
                    final File file = new File(str);
                    final String parent = file.getParent();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(parent);
                    sb.append(File.separator);
                    sb.append(c19848312eU.LIZ);
                    if (new File(StringBuilderCache.release(sb)).exists()) {
                        ObservableEmitter observableEmitter = c19848312eU.LIZIZ;
                        if (observableEmitter != null) {
                            observableEmitter.onNext(parent);
                            return;
                        }
                        return;
                    }
                    Observable.create(new ObservableOnSubscribe() { // from class: X.0PPw
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter observableEmitter2) {
                            File file2 = file;
                            String str2 = parent;
                            FileUtil.unZipFolder(file2.getPath(), str2);
                            if (observableEmitter2 != null) {
                                observableEmitter2.onNext(str2);
                            }
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22(c19848312eU.LIZIZ, 0));
                    return;
                }
                Map<String, String> map = this.i;
                if (map != null) {
                    map.put("result_code", String.valueOf(num));
                }
                InterfaceC19848412eV interfaceC19848412eV2 = this.l;
                C440230H7y.LIZIZ(this.h.path);
                num.intValue();
                ObservableEmitter observableEmitter2 = ((C19848312eU) interfaceC19848412eV2).LIZIZ;
                if (observableEmitter2 == null) {
                    return;
                }
                observableEmitter2.onError(null);
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x005c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:17236060), block:B:34:0x005c */
    /* JADX WARN: Removed duplicated region for block: B:102:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0148  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doInBackground(java.lang.Object[] r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AsyncTaskC19848012eR.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    public AsyncTaskC19848012eR(C19848212eT c19848212eT, C19848612eX c19848612eX, InterfaceC19848412eV interfaceC19848412eV, Task task, Map<String, String> map) {
        this.f4009m = c19848212eT;
        this.h = task;
        this.i = map;
        this.l = interfaceC19848412eV;
        this.k = c19848612eX.LIZLLL;
        this.j = c19848612eX.LJ;
    }
}

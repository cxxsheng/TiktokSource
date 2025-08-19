package Y;

import X.AbstractC735080Slj;
import X.C2268221DjV;
import X.C743850Szs;
import X.InterfaceC722080SDz;
import X.InterfaceC731620Sg9;
import X.InterfaceC741680SwN;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricEffectViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class AObjectS10S1400000_17 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS10S1400000_17 aObjectS10S1400000_17, Object obj) throws JSONException {
        EditLyricStickerScene editLyricStickerScene = (EditLyricStickerScene) aObjectS10S1400000_17.l1;
        editLyricStickerScene.LLJJJIL((AVMusic) aObjectS10S1400000_17.l2, editLyricStickerScene.FI0(), aObjectS10S1400000_17.s0, (JSONArray) aObjectS10S1400000_17.l3, (StickerMobParams) aObjectS10S1400000_17.l4);
        ((LyricEffectViewModel) ((EditLyricStickerScene) aObjectS10S1400000_17.l1).I.getValue()).e.removeObservers((EditLyricStickerScene) aObjectS10S1400000_17.l1);
    }

    public static final void onChanged$2(AObjectS10S1400000_17 aObjectS10S1400000_17, Object obj) throws JSONException {
        EditLyricStickerScene editLyricStickerScene = (EditLyricStickerScene) aObjectS10S1400000_17.l1;
        editLyricStickerScene.LLJJJIL((AVMusic) aObjectS10S1400000_17.l2, editLyricStickerScene.FI0(), aObjectS10S1400000_17.s0, (JSONArray) aObjectS10S1400000_17.l3, (StickerMobParams) aObjectS10S1400000_17.l4);
        ((LyricEffectViewModel) ((EditLyricStickerScene) aObjectS10S1400000_17.l1).I.getValue()).d.removeObservers((EditLyricStickerScene) aObjectS10S1400000_17.l1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS10S1400000_17 aObjectS10S1400000_17, Object obj) {
        InteractStickerData interactStickerDataG00;
        Integer numValueOf;
        List<InteractStickerStruct> pluginStickerStructs;
        List<InteractStickerStruct> pluginStickerStructs2;
        MutableLiveData mutableLiveDataWk;
        if (((Set) obj).contains(aObjectS10S1400000_17.s0)) {
            androidx.lifecycle.Observer observer = (androidx.lifecycle.Observer) ((LinkedHashMap) ((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).Z).get(aObjectS10S1400000_17.s0);
            if (observer != null) {
                InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = (InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1;
                String str = aObjectS10S1400000_17.s0;
                InterfaceC731620Sg9 stickerRestoreApi = infiniEditStickerAdaptComponent.hf0().getStickerRestoreApi();
                if (stickerRestoreApi != null && (mutableLiveDataWk = stickerRestoreApi.wk()) != null) {
                    mutableLiveDataWk.removeObserver(observer);
                }
                infiniEditStickerAdaptComponent.Z.remove(str);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!Intrinsics.areEqual(aObjectS10S1400000_17.s0, "project")) {
                BaseSticker baseSticker = (BaseSticker) aObjectS10S1400000_17.l2;
                if (!(baseSticker instanceof AbstractC735080Slj) || !((AbstractC735080Slj) baseSticker).LLIILII()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    InfiniPackStickerData stickerData = ((InterfaceC741680SwN) aObjectS10S1400000_17.l3).getData().getStickerData();
                    InterfaceC722080SDz interactCompileApi = ((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).hf0().getInteractCompileApi();
                    ArrayList arrayList = null;
                    if (interactCompileApi != null) {
                        interactStickerDataG00 = interactCompileApi.g00(((InterfaceC741680SwN) aObjectS10S1400000_17.l3).getData().getUuid());
                    } else {
                        interactStickerDataG00 = null;
                    }
                    stickerData.setInteractStickerData(interactStickerDataG00);
                    C743850Szs c743850Szs = C743850Szs.LIZJ;
                    StringBuilder sb = new StringBuilder("[updateStickerData] in observer packUuid:");
                    sb.append(aObjectS10S1400000_17.s0);
                    sb.append(" t2 cost:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    sb.append(" interact sticker size:");
                    InteractStickerData interactStickerData = ((InterfaceC741680SwN) aObjectS10S1400000_17.l3).getData().getStickerData().getInteractStickerData();
                    if (interactStickerData != null && (pluginStickerStructs2 = interactStickerData.getPluginStickerStructs()) != null) {
                        numValueOf = Integer.valueOf(pluginStickerStructs2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" types:");
                    InteractStickerData interactStickerData2 = ((InterfaceC741680SwN) aObjectS10S1400000_17.l3).getData().getStickerData().getInteractStickerData();
                    if (interactStickerData2 != null && (pluginStickerStructs = interactStickerData2.getPluginStickerStructs()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pluginStickerStructs, 10));
                        for (InteractStickerStruct interactStickerStruct : pluginStickerStructs) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(interactStickerStruct.getType());
                            sb2.append(", ");
                            arrayList.add(StringBuilderCache.release(sb2));
                        }
                    }
                    sb.append(arrayList);
                    c743850Szs.LJIIJ(sb.toString());
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    List<StickerItemModel> listZ0 = InfiniEditStickerAdaptComponent.Z0((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1, (InterfaceC741680SwN) aObjectS10S1400000_17.l3);
                    if (listZ0 == 0) {
                        return;
                    }
                    InfoStickerModel infoStickerModel = ((InterfaceC741680SwN) aObjectS10S1400000_17.l3).getData().getStickerData().getInfoStickerModel();
                    if (infoStickerModel == null) {
                        infoStickerModel = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).getCreationData().getEditContextModel().getCreationId(), DraftResourceType.ROOT));
                    }
                    List<StickerItemModel> list = infoStickerModel.stickers;
                    if (list != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list) {
                            if (((StickerItemModel) obj2).isSubtitle()) {
                                arrayList2.add(obj2);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNull(next);
                            listZ0.add(next);
                        }
                    }
                    infoStickerModel.stickers = listZ0;
                    ((InterfaceC741680SwN) aObjectS10S1400000_17.l3).getData().getStickerData().setInfoStickerModel(infoStickerModel);
                    C743850Szs c743850Szs2 = C743850Szs.LIZJ;
                    StringBuilder sb3 = new StringBuilder("[updateStickerData] in observer packUuid:");
                    sb3.append(aObjectS10S1400000_17.s0);
                    sb3.append(" t3 cost:");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                    sb3.append(" infoStickerModel size:");
                    sb3.append(listZ0.size());
                    sb3.append(" types:");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZ0, 10));
                    for (StickerItemModel stickerItemModel : listZ0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(stickerItemModel.type);
                        sb4.append(", ");
                        arrayList3.add(StringBuilderCache.release(sb4));
                    }
                    sb3.append(arrayList3);
                    c743850Szs2.LJIIJ(sb3.toString());
                    ((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).U0((BaseSticker) aObjectS10S1400000_17.l2, (EditStickerAdaptApi.StickerEventType) aObjectS10S1400000_17.l4, true, true);
                    return;
                }
            }
            InterfaceC722080SDz interactCompileApi2 = ((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).hf0().getInteractCompileApi();
            if (interactCompileApi2 != null) {
                interactCompileApi2.EB(((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).getCreationData().getEditorData().getProjectStickerData());
            }
            C743850Szs c743850Szs3 = C743850Szs.LIZJ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[updateStickerData] in observer packUuid:");
            sb5.append(aObjectS10S1400000_17.s0);
            sb5.append(" t1 cost:");
            sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb5.append(" project sticker size:");
            sb5.append(((InfiniEditStickerAdaptComponent) aObjectS10S1400000_17.l1).getCreationData().getEditorData().getProjectStickerData().getAllProjectStickerStruct().size());
            c743850Szs3.LJIIJ(StringBuilderCache.release(sb5));
        }
    }

    public AObjectS10S1400000_17(Object obj, Object obj2, String str, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
        this.l4 = obj4;
    }
}

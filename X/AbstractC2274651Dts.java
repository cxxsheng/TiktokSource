package X;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.SceneGlobalConfig;
import com.bytedance.scene.State;
import com.bytedance.scene.group.GroupRecord;
import com.bytedance.scene.utlity.SceneInstanceUtility;
import com.bytedance.scene.utlity.SceneInternalException;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.1Dts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2274651Dts extends Scene implements InterfaceC2273751DsQ {
    public static final InterfaceC2275021DuT EMPTY_ANIMATION_FACTORY = new InterfaceC2275021DuT() { // from class: X.1DuF
        @Override // X.InterfaceC2275021DuT
        public final C2275281Dut LIZ() {
            return null;
        }
    };
    public final List<C2268911Dkc<InterfaceC2274701Dtx, Boolean>> mLifecycleCallbacks = new ArrayList();
    public boolean mSupportRestore = true;
    public final boolean mSceneLifecycleCallbackObjectCreationOpt = SceneGlobalConfig.LIZIZ;
    public final C2274661Dtt mGroupSceneManager = new C2274661Dtt(this);

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.scene.group.GroupScene.replacePlaceHolderViewToTargetScene()");
    }

    @Override // X.InterfaceC2273751DsQ
    public final void disableSupportRestore() {
        this.mSupportRestore = false;
    }

    @Override // com.bytedance.scene.Scene
    public abstract ViewGroup onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public void onPostActivityCreated() {
    }

    public void onPostResume() {
    }

    public void onPostStart() {
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchDetachActivity() {
        super.dispatchDetachActivity();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchDetachScene() {
        super.dispatchDetachScene();
    }

    public C2274661Dtt getGroupSceneManager() {
        return this.mGroupSceneManager;
    }

    @Override // X.InterfaceC2273751DsQ
    public final boolean isSupportRestore() {
        return this.mSupportRestore;
    }

    @Override // X.InterfaceC2273751DsQ
    public final List<Scene> getSceneList() {
        return this.mGroupSceneManager.LJII();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchDestroy() {
        if (isSeparateCreateFromCreateView()) {
            dispatchChildrenState(State.NONE);
        }
        super.dispatchDestroy();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchPause() {
        dispatchVisibleChildrenState(State.STARTED);
        super.dispatchPause();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchResume() {
        super.dispatchResume();
        dispatchVisibleChildrenState(State.RESUMED);
        onPostResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchStart() {
        super.dispatchStart();
        dispatchVisibleChildrenState(State.STARTED);
        onPostStart();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchStop() {
        dispatchVisibleChildrenState(State.ACTIVITY_CREATED);
        super.dispatchStop();
    }

    public final void beginTransaction() {
        C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        if (!c2274661Dtt.LJII) {
            c2274661Dtt.LJII = true;
            return;
        }
        throw new IllegalStateException("you must call commitTransaction before another beginTransaction");
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchDestroyView() {
        if (isSeparateCreateFromCreateView()) {
            dispatchChildrenState(State.CREATED);
        } else {
            dispatchChildrenState(State.NONE);
        }
        super.dispatchDestroyView();
    }

    private void replacePlaceHolderViewToTargetScene() throws Resources.NotFoundException {
        Scene sceneLIZIZ;
        ArrayList arrayList = new ArrayList();
        extractScenePlaceHolder(arrayList, (ViewGroup) requireView());
        if (arrayList.size() == 0) {
            return;
        }
        if (!isSupportRestore()) {
            SparseArray sparseArray = new SparseArray();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C834580Whp c834580Whp = (C834580Whp) arrayList.get(i);
                ViewGroup viewGroup = (ViewGroup) c834580Whp.getParent();
                int id = viewGroup.getId();
                if (id != -1) {
                    if (sparseArray.get(id) == null) {
                        sparseArray.put(id, viewGroup);
                    } else if (sparseArray.get(id) != viewGroup) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ScenePlaceHolderView' parent ViewGroup should have unique id, the duplicate id is ");
                        sb.append(C2273811DsW.LIZIZ(id, requireSceneContext()));
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    ViewGroup.LayoutParams layoutParams = c834580Whp.getLayoutParams();
                    String sceneName = c834580Whp.getSceneName();
                    String sceneTag = c834580Whp.getSceneTag();
                    Bundle arguments = c834580Whp.getArguments();
                    InterfaceC709770Rm0 sceneComponentFactory = c834580Whp.getSceneComponentFactory();
                    if (sceneComponentFactory == null || (sceneLIZIZ = sceneComponentFactory.LIZ(requireSceneContext().getClassLoader(), sceneName, arguments)) == null) {
                        sceneLIZIZ = SceneInstanceUtility.LIZIZ(requireSceneContext(), arguments, sceneName);
                    }
                    int iIndexOfChild = viewGroup.indexOfChild(c834580Whp);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c834580Whp);
                    if (c834580Whp.getVisibility() == 0) {
                        add(id, sceneLIZIZ, sceneTag);
                    } else if (c834580Whp.getVisibility() == 8) {
                        beginTransaction();
                        add(id, sceneLIZIZ, sceneTag);
                        hide(sceneLIZIZ);
                        commitTransaction();
                    } else {
                        throw new IllegalStateException("ScenePlaceHolderView's visibility can't be View.INVISIBLE, use View.VISIBLE or View.GONE instead");
                    }
                    View viewRequireView = sceneLIZIZ.requireView();
                    if (c834580Whp.getId() != -1) {
                        if (viewRequireView.getId() == -1) {
                            android_view_View_fork_by_sceneContext_setId(viewRequireView, c834580Whp.getId());
                        } else if (c834580Whp.getId() != viewRequireView.getId()) {
                            throw new IllegalStateException(String.format("ScenePlaceHolderView's id %s is different from Scene root view's id %s", C2273811DsW.LIZIZ(c834580Whp.getId(), requireSceneContext()), C2273811DsW.LIZIZ(viewRequireView.getId(), requireSceneContext())));
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewRequireView);
                    viewGroup.addView(viewRequireView, iIndexOfChild, layoutParams);
                } else {
                    throw new IllegalArgumentException("ScenePlaceHolderView parent id can't be View.NO_ID");
                }
            }
            return;
        }
        throw new IllegalStateException("ScenePlaceHolderView can only be used when support restore is disabled");
    }

    public final void commitTransaction() {
        final C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        if (c2274661Dtt.LJII) {
            if (((ArrayList) c2274661Dtt.LJIIIIZZ).size() > 0) {
                Iterator it = ((ArrayList) c2274661Dtt.LJIIIIZZ).iterator();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (it.hasNext()) {
                    AbstractC2274791Du6 abstractC2274791Du6 = (AbstractC2274791Du6) it.next();
                    List arrayList = (List) linkedHashMap.get(abstractC2274791Du6.LIZ);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(abstractC2274791Du6.LIZ, arrayList);
                    }
                    arrayList.add(abstractC2274791Du6);
                }
                loop1: for (final Scene scene : linkedHashMap.keySet()) {
                    List list = (List) linkedHashMap.get(scene);
                    State state = scene.getState();
                    final State state2 = ((AbstractC2274791Du6) list.get(list.size() - 1)).LIZIZ;
                    final boolean z = ((AbstractC2274791Du6) list.get(list.size() - 1)).LIZJ;
                    final boolean z2 = ((AbstractC2274791Du6) list.get(list.size() - 1)).LIZLLL;
                    final boolean z3 = ((AbstractC2274791Du6) list.get(list.size() - 1)).LJ;
                    if (state != state2 || z || z2 || z3) {
                        if (state == State.NONE) {
                            int size = list.size();
                            while (true) {
                                size--;
                                if (size < 0) {
                                    break loop1;
                                }
                                AbstractC2274791Du6 abstractC2274791Du62 = (AbstractC2274791Du6) list.get(size);
                                if (abstractC2274791Du62 instanceof C2274901DuH) {
                                    C2274901DuH c2274901DuH = (C2274901DuH) abstractC2274791Du62;
                                    if (c2274901DuH != null) {
                                        if (((HashMap) c2274661Dtt.LIZJ.LIZJ).get(c2274901DuH.LJIIJJI) == null) {
                                            final int i = c2274901DuH.LJIIJ;
                                            final String str = c2274901DuH.LJIIJJI;
                                            C2274661Dtt.LJ(new AbstractC2274681Dtv(c2274661Dtt, scene, i, str, state2, z, z2, z3) { // from class: X.1Du4
                                                @Override // X.AbstractC2274681Dtv
                                                public final void LIZIZ(boolean z4) {
                                                    if (this.LIZ.getView() != null && this.LIZLLL) {
                                                        C2274661Dtt.LJIIJJI(this.LIZ, 8);
                                                    }
                                                }

                                                @Override // X.AbstractC2274681Dtv
                                                public final void LIZJ(boolean z4) {
                                                    if (this.LIZ.getView() != null && this.LIZJ) {
                                                        C2274661Dtt.LJIIJJI(this.LIZ, 0);
                                                    }
                                                }
                                            });
                                        } else {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("already have a Scene with tag ");
                                            sb.append(c2274901DuH.LJIIJJI);
                                            throw new IllegalStateException(StringBuilderCache.release(sb));
                                        }
                                    }
                                }
                            }
                            throw new IllegalStateException("you must add Scene first");
                        }
                        final int i2 = -1;
                        final String str2 = null;
                        C2274661Dtt.LJ(new AbstractC2274681Dtv(c2274661Dtt, scene, i2, str2, state2, z, z2, z3) { // from class: X.1Du4
                            @Override // X.AbstractC2274681Dtv
                            public final void LIZIZ(boolean z4) {
                                if (this.LIZ.getView() != null && this.LIZLLL) {
                                    C2274661Dtt.LJIIJJI(this.LIZ, 8);
                                }
                            }

                            @Override // X.AbstractC2274681Dtv
                            public final void LIZJ(boolean z4) {
                                if (this.LIZ.getView() != null && this.LIZJ) {
                                    C2274661Dtt.LJIIJJI(this.LIZ, 0);
                                }
                            }
                        });
                    }
                }
                ((ArrayList) c2274661Dtt.LJIIIIZZ).clear();
            }
            c2274661Dtt.LJII = false;
            return;
        }
        throw new IllegalStateException("you must call beginTransaction before commitTransaction");
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchAttachActivity(Activity activity) {
        super.dispatchAttachActivity(activity);
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchSaveInstanceState(Bundle bundle) {
        super.dispatchSaveInstanceState(bundle);
    }

    public final boolean isShow(Scene scene) {
        return isShowing(scene);
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchActivityCreated(Bundle bundle) {
        super.dispatchActivityCreated(bundle);
        dispatchChildrenState(State.ACTIVITY_CREATED);
        onPostActivityCreated();
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchCreate(Bundle bundle) {
        super.dispatchCreate(bundle);
        if (isSeparateCreateFromCreateView()) {
            dispatchChildrenState(State.CREATED);
        }
    }

    public final void hide(Scene scene) {
        hide(scene, EMPTY_ANIMATION_FACTORY);
    }

    public final boolean isAdded(Scene scene) {
        if (this.mGroupSceneManager.LJFF(scene) != null) {
            return true;
        }
        return false;
    }

    public final boolean isShowing(Scene scene) {
        if (this.mGroupSceneManager.LJFF(scene) == null) {
            return false;
        }
        return !r0.d;
    }

    public final void remove(Scene scene) {
        remove(scene, EMPTY_ANIMATION_FACTORY);
    }

    public final void show(Scene scene) {
        show(scene, EMPTY_ANIMATION_FACTORY);
    }

    public final <T extends Scene> T findSceneByTag(String str) {
        GroupRecord groupRecord;
        C20342614c1.LIZ();
        if (str == null || (groupRecord = (GroupRecord) ((HashMap) this.mGroupSceneManager.LIZJ.LIZJ).get(str)) == null) {
            return null;
        }
        return (T) groupRecord.b;
    }

    public final String findTagByScene(Scene scene) {
        GroupRecord groupRecordLJFF;
        C20342614c1.LIZ();
        if (scene == null || (groupRecordLJFF = this.mGroupSceneManager.LJFF(scene)) == null) {
            return null;
        }
        return groupRecordLJFF.c;
    }

    private void dispatchChildrenState(State state) {
        final C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        List<Scene> listLJII = c2274661Dtt.LJII();
        for (int i = 0; i <= listLJII.size() - 1; i++) {
            final Scene scene = listLJII.get(i);
            if (c2274661Dtt.LIZJ(scene)) {
                c2274661Dtt.LIZ(scene);
                c2274661Dtt.LJIIIZ(c2274661Dtt.LIZ, scene, state, false, new Runnable() { // from class: X.1DuA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2274661Dtt.LIZLLL(scene);
                    }
                });
            }
        }
    }

    private void dispatchVisibleChildrenState(State state) {
        final C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        List listUnmodifiableList = Collections.unmodifiableList(c2274661Dtt.LIZJ.LIZ);
        for (int i = 0; i <= listUnmodifiableList.size() - 1; i++) {
            GroupRecord groupRecord = (GroupRecord) listUnmodifiableList.get(i);
            if (!groupRecord.d) {
                final Scene scene = groupRecord.b;
                if (c2274661Dtt.LIZJ(scene)) {
                    c2274661Dtt.LIZ(scene);
                    c2274661Dtt.LJIIIZ(c2274661Dtt.LIZ, groupRecord.b, state, false, new Runnable() { // from class: X.1DuB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c2274661Dtt.LIZLLL(scene);
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchAttachScene(Scene scene) {
        super.dispatchAttachScene(scene);
        this.mGroupSceneManager.LJI = isSeparateCreateFromCreateView();
        if (scene != 0) {
            if (scene instanceof InterfaceC2273751DsQ) {
                if (!((InterfaceC2273751DsQ) scene).isSupportRestore()) {
                    disableSupportRestore();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown parent Scene type ");
                sb.append(scene.getClass());
                throw new SceneInternalException(StringBuilderCache.release(sb));
            }
        }
    }

    public final void unregisterChildSceneLifecycleCallbacks(InterfaceC2274701Dtx interfaceC2274701Dtx) {
        C20342614c1.LIZ();
        int size = this.mLifecycleCallbacks.size();
        for (int i = 0; i < size; i++) {
            if (this.mLifecycleCallbacks.get(i).LIZ == interfaceC2274701Dtx) {
                C2268911Dkc<InterfaceC2274701Dtx, Boolean> c2268911Dkc = this.mLifecycleCallbacks.get(i);
                if (c2268911Dkc != null) {
                    this.mLifecycleCallbacks.remove(c2268911Dkc);
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC2273751DsQ
    public String getSceneDebugInfo(Scene scene) {
        if (scene.getParentScene() == null) {
            return null;
        }
        if (scene.getParentScene() == this) {
            String strFindTagByScene = findTagByScene(scene);
            boolean z = !isShow(scene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tag: ");
            sb.append(strFindTagByScene);
            sb.append(" ");
            StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
            if (z) {
                sb2.append("hidden ");
            }
            return sb2.toString();
        }
        throw new IllegalArgumentException("Scene parent is incorrect");
    }

    public final ViewGroup findContainerById(int i) throws Resources.NotFoundException {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), i);
        if (viewGroup != null) {
            for (View view = viewGroup; view != null && view != getView(); view = (View) view.getParent()) {
                Scene scene = (Scene) view.getTag(R.id.cvw);
                if (scene != null) {
                    throw new IllegalArgumentException(String.format("cant add Scene to child Scene %s view hierarchy ", scene.toString()));
                }
            }
            return viewGroup;
        }
        try {
            String resourceName = getResources().getResourceName(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ");
            sb.append(resourceName);
            sb.append(" view not found");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sce.gr.GroupScene", "findContainerById", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" ");
            sb2.append(i);
            sb2.append(" view not found");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            if (!bundle.getBoolean("bd-scene-group:support_restore", isSupportRestore())) {
                disableSupportRestore();
            }
            if (isSupportRestore()) {
                final C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
                Activity activityRequireActivity = requireActivity();
                C2274731Du0 c2274731Du0 = c2274661Dtt.LIZJ;
                List<GroupRecord> list = c2274731Du0.LIZ;
                if (list != null && ((ArrayList) list).size() > 0) {
                    throw new IllegalStateException("mSceneList size is not zero, Scene is added before restore");
                }
                ArrayList arrayList = new ArrayList(bundle.getParcelableArrayList("bd-scene-nav:group_stack"));
                c2274731Du0.LIZ = arrayList;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    GroupRecord groupRecord = (GroupRecord) it.next();
                    Scene sceneLIZIZ = SceneInstanceUtility.LIZIZ(activityRequireActivity, null, groupRecord.f);
                    groupRecord.b = sceneLIZIZ;
                    ((HashMap) c2274731Du0.LIZIZ).put(sceneLIZIZ, groupRecord);
                    ((HashMap) c2274731Du0.LIZJ).put(groupRecord.c, groupRecord);
                }
                List listUnmodifiableList = Collections.unmodifiableList(c2274661Dtt.LIZJ.LIZ);
                if (listUnmodifiableList.size() != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("bd-scene-nav:group_scene_manager");
                    for (int i = 0; i <= listUnmodifiableList.size() - 1; i++) {
                        GroupRecord groupRecord2 = (GroupRecord) listUnmodifiableList.get(i);
                        final Scene scene = groupRecord2.b;
                        groupRecord2.g = (Bundle) parcelableArrayList.get(i);
                        if (c2274661Dtt.LIZJ(scene)) {
                            c2274661Dtt.LIZ(scene);
                            AbstractC2274651Dts abstractC2274651Dts = c2274661Dtt.LIZ;
                            c2274661Dtt.LJIIIZ(abstractC2274651Dts, scene, abstractC2274651Dts.getState(), false, new Runnable() { // from class: X.1DuC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c2274661Dtt.LIZLLL(scene);
                                }
                            });
                        } else {
                            throw new SceneInternalException("Scene is not found");
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!bundle.containsKey("bd-scene-group:support_restore")) {
            bundle.putBoolean("bd-scene-group:support_restore", isSupportRestore());
            if (isSupportRestore()) {
                C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
                C2274731Du0 c2274731Du0 = c2274661Dtt.LIZJ;
                c2274731Du0.getClass();
                ArrayList arrayList = new ArrayList(c2274731Du0.LIZ);
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (int i = 0; i <= arrayList.size() - 1; i++) {
                    GroupRecord groupRecord = (GroupRecord) arrayList.get(i);
                    if (groupRecord.b.isSceneRestoreEnabled()) {
                        arrayList2.add(groupRecord);
                    }
                }
                bundle.putParcelableArrayList("bd-scene-nav:group_stack", new ArrayList<>(arrayList2));
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                List<Scene> listLJII = c2274661Dtt.LJII();
                for (int i2 = 0; i2 <= listLJII.size() - 1; i2++) {
                    Scene scene = listLJII.get(i2);
                    if (scene.isSceneRestoreEnabled()) {
                        Bundle bundle2 = new Bundle();
                        scene.dispatchSaveInstanceState(bundle2);
                        arrayList3.add(bundle2);
                    }
                }
                bundle.putParcelableArrayList("bd-scene-nav:group_scene_manager", arrayList3);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("outState already contains key bd-scene-group:support_restore");
    }

    public static InterfaceC2275021DuT buildAnimatorFactory(final Scene scene, final int i) {
        return new InterfaceC2275021DuT() { // from class: X.1DuD
            @Override // X.InterfaceC2275021DuT
            public final C2275281Dut LIZ() {
                if (i == 0) {
                    return null;
                }
                return C2275281Dut.LIZJ(i, scene.requireActivity());
            }
        };
    }

    public final void hide(Scene scene, int i) {
        hide(scene, buildAnimatorFactory(scene, i));
    }

    public final void remove(Scene scene, int i) {
        remove(scene, buildAnimatorFactory(scene, i));
    }

    public final void show(Scene scene, int i) {
        show(scene, buildAnimatorFactory(scene, i));
    }

    public final <T extends Scene> T createOrReuse(String str, InterfaceC970800bGF<T> interfaceC970800bGF) {
        T t2 = (T) findSceneByTag(str);
        if (t2 == null) {
            return interfaceC970800bGF.call();
        }
        return t2;
    }

    public final void registerChildSceneLifecycleCallbacks(InterfaceC2274701Dtx interfaceC2274701Dtx, boolean z) {
        C20342614c1.LIZ();
        this.mLifecycleCallbacks.add(new C2268911Dkc<>(interfaceC2274701Dtx, Boolean.valueOf(z)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void extractScenePlaceHolder(List<C834580Whp> list, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount == 0) {
            return;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C834580Whp) {
                list.add(childAt);
            } else if (childAt instanceof ViewGroup) {
                extractScenePlaceHolder(list, (ViewGroup) childAt);
            }
        }
    }

    private void hide(final Scene scene, final InterfaceC2275021DuT interfaceC2275021DuT) {
        C20342614c1.LIZ();
        final C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        c2274661Dtt.LIZIZ(scene);
        if (!c2274661Dtt.LJII && c2274661Dtt.LIZJ.LIZ(scene) == null) {
            throw new IllegalStateException("Target scene is not find");
        }
        AbstractC2274681Dtv abstractC2274681Dtv = new AbstractC2274681Dtv(c2274661Dtt, scene, interfaceC2275021DuT) { // from class: X.1DuI
            public final InterfaceC2275021DuT LJIIJ;

            @Override // X.AbstractC2274681Dtv
            public final void LIZIZ(boolean z) {
                final C2275281Dut c2275281DutLIZ;
                final View view = this.LIZ.getView();
                if (view == null) {
                    return;
                }
                C2274661Dtt.LJIIJJI(this.LIZ, 8);
                if (!z || (c2275281DutLIZ = this.LJIIJ.LIZ()) == null) {
                    return;
                }
                final int visibility = view.getVisibility();
                view.setVisibility(0);
                c2275281DutLIZ.LIZ(new Runnable() { // from class: X.1DuM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2274661Dtt.LJIIIZ.remove(this.c.LIZ);
                        view.setVisibility(visibility);
                    }
                });
                C2274661Dtt.LJIIIZ.put(this.LIZ, new C2275201Dul() { // from class: X.1DuQ
                    @Override // X.C2275201Dul
                    public final void LIZ() {
                        super.LIZ();
                        c2275281DutLIZ.LIZIZ();
                    }
                });
                c2275281DutLIZ.LJ(this.LIZ.getView());
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                State state = State.ACTIVITY_CREATED;
                State state2 = c2274661Dtt.LIZ.getState();
                super(c2274661Dtt, scene, -1, null, state.value >= state2.value ? state2 : state, false, true, false);
                this.LJIIJ = interfaceC2275021DuT;
            }
        };
        if (c2274661Dtt.LJII) {
            ((ArrayList) c2274661Dtt.LJIIIIZZ).add(abstractC2274681Dtv);
        } else {
            C2274661Dtt.LJ(abstractC2274681Dtv);
        }
    }

    private void remove(Scene scene, InterfaceC2275021DuT interfaceC2275021DuT) {
        C20342614c1.LIZ();
        C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        c2274661Dtt.LIZIZ(scene);
        if (!c2274661Dtt.LJII && c2274661Dtt.LIZJ.LIZ(scene) == null) {
            throw new IllegalStateException("Target scene is not find");
        }
        C2274921DuJ c2274921DuJ = new C2274921DuJ(c2274661Dtt, scene, interfaceC2275021DuT);
        if (c2274661Dtt.LJII) {
            ((ArrayList) c2274661Dtt.LJIIIIZZ).add(c2274921DuJ);
        } else {
            C2274661Dtt.LJ(c2274921DuJ);
        }
    }

    private void show(final Scene scene, final InterfaceC2275021DuT interfaceC2275021DuT) {
        C20342614c1.LIZ();
        final C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
        c2274661Dtt.LIZIZ(scene);
        if (!c2274661Dtt.LJII && c2274661Dtt.LIZJ.LIZ(scene) == null) {
            throw new IllegalStateException("Target scene is not find");
        }
        AbstractC2274681Dtv abstractC2274681Dtv = new AbstractC2274681Dtv(c2274661Dtt, scene, interfaceC2275021DuT) { // from class: X.1DuK
            public final InterfaceC2275021DuT LJIIJ;

            @Override // X.AbstractC2274681Dtv
            public final void LIZJ(boolean z) {
                if (this.LIZ.getView() == null) {
                    return;
                }
                C2274661Dtt.LJIIJJI(this.LIZ, 0);
            }

            @Override // X.AbstractC2274681Dtv
            public final void LIZIZ(boolean z) {
                View view;
                final C2275281Dut c2275281DutLIZ;
                if (!z || (view = this.LIZ.getView()) == null || (c2275281DutLIZ = this.LJIIJ.LIZ()) == null) {
                    return;
                }
                c2275281DutLIZ.LIZ(new Runnable() { // from class: X.1DuO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2274661Dtt.LJIIIZ.remove(this.a.LIZ);
                    }
                });
                C2274661Dtt.LJIIIZ.put(this.LIZ, new C2275201Dul() { // from class: X.1DuS
                    @Override // X.C2275201Dul
                    public final void LIZ() {
                        super.LIZ();
                        c2275281DutLIZ.LIZIZ();
                    }
                });
                c2275281DutLIZ.LJ(view);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                State state = State.RESUMED;
                State state2 = c2274661Dtt.LIZ.getState();
                super(c2274661Dtt, scene, -1, null, state.value >= state2.value ? state2 : state, true, false, false);
                this.LJIIJ = interfaceC2275021DuT;
            }
        };
        if (c2274661Dtt.LJII) {
            ((ArrayList) c2274661Dtt.LJIIIIZZ).add(abstractC2274681Dtv);
        } else {
            C2274661Dtt.LJ(abstractC2274681Dtv);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void dispatchCreateView(Bundle bundle, ViewGroup viewGroup) throws Resources.NotFoundException {
        super.dispatchCreateView(bundle, viewGroup);
        if (getView() instanceof ViewGroup) {
            this.mGroupSceneManager.LIZIZ = (ViewGroup) getView();
            replacePlaceHolderViewToTargetScene();
            dispatchChildrenState(State.VIEW_CREATED);
            return;
        }
        throw new IllegalArgumentException("GroupScene onCreateView view must be ViewGroup");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIIJ(scene);
                }
            }
        }
        super.dispatchOnPreSceneDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreScenePaused(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILL(scene);
                }
            }
        }
        super.dispatchOnPreScenePaused(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneResumed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJ(scene);
                }
            }
        }
        super.dispatchOnPreSceneResumed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneStarted(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIZILJ(scene);
                }
            }
        }
        super.dispatchOnPreSceneStarted(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneStopped(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIIJZLJL(scene);
                }
            }
        }
        super.dispatchOnPreSceneStopped(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneViewDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIIZ(scene);
                }
            }
        }
        super.dispatchOnPreSceneViewDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIFFI(scene);
                }
            }
        }
        super.dispatchOnSceneDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnScenePaused(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJFF(scene);
                }
            }
        }
        super.dispatchOnScenePaused(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneResumed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZ(scene);
                }
            }
        }
        super.dispatchOnSceneResumed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneStarted(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIJ(scene);
                }
            }
        }
        super.dispatchOnSceneStarted(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneStopped(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJ(scene);
                }
            }
        }
        super.dispatchOnSceneStopped(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneViewDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJI(scene);
                }
            }
        }
        super.dispatchOnSceneViewDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILJJIL();
                }
            }
        }
        super.dispatchOnSuperSceneDestroyed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperScenePaused(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJ();
                }
            }
        }
        super.dispatchOnSuperScenePaused(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneResumed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJII();
                }
            }
        }
        super.dispatchOnSuperSceneResumed(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneStarted(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJI();
                }
            }
        }
        super.dispatchOnSuperSceneStarted(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneStopped(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZIZ();
                }
            }
        }
        super.dispatchOnSuperSceneStopped(scene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneViewDestroyed(Scene scene, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILLIIL();
                }
            }
        }
        super.dispatchOnSuperSceneViewDestroyed(scene, z);
    }

    public final void add(int i, Scene scene, String str) throws Resources.NotFoundException {
        addInstance(i, scene, str, EMPTY_ANIMATION_FACTORY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIILIIL(scene);
                }
            }
        }
        super.dispatchOnPreSceneActivityCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJI(scene);
                }
            }
        }
        super.dispatchOnPreSceneCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZJ();
                }
            }
        }
        super.dispatchOnPreSceneSaveInstanceState(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnPreSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJII(scene);
                }
            }
        }
        super.dispatchOnPreSceneViewCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJJ(scene);
                }
            }
        }
        super.dispatchOnSceneActivityCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJJIII(scene);
                }
            }
        }
        super.dispatchOnSceneCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIIIZZ();
                }
            }
        }
        super.dispatchOnSceneSaveInstanceState(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void dispatchOnSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIL(scene);
                }
            }
        }
        super.dispatchOnSceneViewCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneActivityCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIIJJI();
                }
            }
        }
        super.dispatchOnSuperSceneActivityCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LIZLLL();
                }
            }
        }
        super.dispatchOnSuperSceneCreated(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneSaveInstanceState(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIJJLI();
                }
            }
        }
        super.dispatchOnSuperSceneSaveInstanceState(scene, bundle, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public void dispatchOnSuperSceneViewCreated(Scene scene, Bundle bundle, boolean z) {
        if (scene != this && (!this.mSceneLifecycleCallbackObjectCreationOpt || this.mLifecycleCallbacks.size() != 0)) {
            Iterator it = new ArrayList(this.mLifecycleCallbacks).iterator();
            while (it.hasNext()) {
                C2268911Dkc c2268911Dkc = (C2268911Dkc) it.next();
                if (z || ((Boolean) c2268911Dkc.LIZIZ).booleanValue()) {
                    ((InterfaceC2274701Dtx) c2268911Dkc.LIZ).LJIL();
                }
            }
        }
        super.dispatchOnSuperSceneViewCreated(scene, bundle, z);
    }

    public final void add(int i, Scene scene, String str, int i2) throws Resources.NotFoundException {
        addInstance(i, scene, str, buildAnimatorFactory(scene, i2));
    }

    private void addInstance(int i, Scene scene, String str, InterfaceC2275021DuT interfaceC2275021DuT) throws Resources.NotFoundException {
        String strValueOf;
        C20342614c1.LIZ();
        if (!TextUtils.isEmpty(str)) {
            if (scene != this) {
                if (isAdded(scene)) {
                    int i2 = this.mGroupSceneManager.LIZJ.LIZ(scene).a;
                    if (i2 == i) {
                        String str2 = this.mGroupSceneManager.LIZJ.LIZ(scene).c;
                        if (!str2.equals(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Scene is already added, tag ");
                            sb.append(str2);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else {
                        try {
                            strValueOf = getResources().getResourceName(i2);
                        } catch (Resources.NotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.sce.gr.GroupScene", "addInstance", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                            strValueOf = String.valueOf(i2);
                        }
                        throw new IllegalArgumentException("Scene is already added to another container, viewId " + strValueOf);
                    }
                } else {
                    Scene sceneFindSceneByTag = findSceneByTag(str);
                    if (sceneFindSceneByTag != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("already have a Scene ");
                        sb2.append(sceneFindSceneByTag.toString());
                        sb2.append(" with tag ");
                        sb2.append(str);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                }
                if (scene.getParentScene() != null && scene.getParentScene() != this) {
                    throw new IllegalArgumentException("Scene already has a parent, parent " + scene.getParentScene());
                }
                if (isSupportRestore() && scene.isSceneRestoreEnabled() && !SceneInstanceUtility.LIZJ(scene)) {
                    throw new IllegalArgumentException("Scene " + scene.getClass().getName() + " must be a public class or public static class, and have only one parameterless constructor to be properly recreated from instance state.");
                }
                C2274661Dtt c2274661Dtt = this.mGroupSceneManager;
                c2274661Dtt.LIZIZ(scene);
                C2274901DuH c2274901DuH = new C2274901DuH(c2274661Dtt, i, scene, str, interfaceC2275021DuT);
                if (c2274661Dtt.LJII) {
                    ((ArrayList) c2274661Dtt.LJIIIIZZ).add(c2274901DuH);
                    return;
                } else {
                    C2274661Dtt.LJ(c2274901DuH);
                    return;
                }
            }
            throw new IllegalArgumentException("GroupScene can't be added to itself");
        }
        throw new IllegalArgumentException("tag can't be empty");
    }
}
